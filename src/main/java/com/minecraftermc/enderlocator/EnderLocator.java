package com.minecraftermc.enderlocator;

import com.minecraftermc.enderlocator.item.enderDust;
import com.minecraftermc.enderlocator.item.enderDustCollector;
import com.minecraftermc.enderlocator.item.enderLocatorItem;
import com.minecraftermc.enderlocator.item.sunArtifact;
import com.minecraftermc.enderlocator.item.enderEnergySword;
import com.minecraftermc.enderlocator.item.testBlockItem;
import com.minecraftermc.enderlocator.loot.AddItemModifier;
import com.minecraftermc.enderlocator.loot.ModLootModifiers;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.component.DataComponents;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.Tool;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootModifier;
import net.neoforged.neoforge.registries.*;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(EnderLocator.MODID)
public class EnderLocator {
    // Define mod id in a common place for everything to reference
    public static final String MODID = "enderlocator";
    // Directly reference a slf4j logger
    public static final Logger LOGGER = LogUtils.getLogger();
    // Create a Deferred Register to hold Blocks which will all be registered under the "enderlocator" namespace
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MODID);
    // Create a Deferred Register to hold Items which will all be registered under the "enderlocator" namespace
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);
    // Create a Deferred Register to hold CreativeModeTabs which will all be registered under the "enderlocator" namespace
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);


    // Creates a new Block with the id "enderlocator:example_block", combining the namespace and path
    public static final DeferredBlock<Block> ENDER_LOCATOR_BLOCK = BLOCKS.registerSimpleBlock("ender_locator_block", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    // Creates a new BlockItem with the id "enderlocator:example_block", combining the namespace and path
    //public static final DeferredItem<BlockItem> ENDER_LOCATOR_BLOCK_ITEM = ITEMS.registerItem("ender_locator_block", () -> new testBlockItem(ENDER_LOCATOR_BLOCK.get(),new Item.Properties()), );
    public static final DeferredItem<BlockItem> ENDER_LOCATOR_BLOCK_ITEM = ITEMS.register("ender_locator_block", () -> new testBlockItem(ENDER_LOCATOR_BLOCK.get(),new Item.Properties()));
    // Creates a new food item with the id "enderlocator:example_id", nutrition 1 and saturation 2
    public static final DeferredItem<Item> ENDER_LOCATOR = ITEMS.registerItem("ender_locator", enderLocatorItem::new, new Item.Properties().durability(8));
    public static final DeferredItem<Item> ENDER_DUST_COLLECTOR = ITEMS.registerItem("metal_brush", enderDustCollector::new, new Item.Properties().durability(8));
    public static final DeferredItem<Item> DIAMOND_ENDER_DUST_COLLECTOR = ITEMS.registerItem("diamond_metal_brush", enderDustCollector::new, new Item.Properties().durability(512));
    public static final DeferredItem<Item> ENDER_DUST = ITEMS.registerItem("ender_dust", enderDust::new ,new Item.Properties());
    public static final DeferredItem<Item> SUN_ARTIFACT = ITEMS.registerItem("sun_artifact", sunArtifact::new ,new Item.Properties().stacksTo(1));
    public static final DeferredItem<Item> DESTROYED_SUN_ARTIFACT = ITEMS.registerSimpleItem("destroyed_sun_artifact",new Item.Properties().stacksTo(1));
    public static final DeferredItem<Item> ENDER_ENERGY_SWORD = ITEMS.registerItem(
            "ender_energy_sword",
            enderEnergySword::new,
                    new Item.Properties()
                            .rarity(Rarity.EPIC)
                            .durability(500)
                            .component(DataComponents.TOOL, enderEnergySword.createToolProperties())
                            .attributes(enderEnergySword.createAttributes())

    );

    // Creates a creative tab with the id "enderlocator:example_tab" for the example item, that is placed after the combat tab
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> ENDER_LOCATOR_TAB = CREATIVE_MODE_TABS.register("ender_locator_tab", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.enderlocator")) //The language key for the title of your CreativeModeTab
            .withTabsBefore(CreativeModeTabs.COMBAT)
            .icon(() -> ENDER_LOCATOR.get().getDefaultInstance())
            .displayItems((parameters, output) -> {
                output.accept(ENDER_LOCATOR.get());// Add the example item to the tab. For your own tabs, this method is preferred over the event
                output.accept(ENDER_DUST_COLLECTOR.get());
                output.accept(DIAMOND_ENDER_DUST_COLLECTOR.get());
                output.accept(ENDER_DUST.get());
                output.accept(DESTROYED_SUN_ARTIFACT.get());
                output.accept(SUN_ARTIFACT.get());
                output.accept(ENDER_ENERGY_SWORD.get());
            }).build());

    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    public EnderLocator(IEventBus modEventBus, ModContainer modContainer) {
        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);

        // Register the Deferred Register to the mod event bus so blocks get registered
        BLOCKS.register(modEventBus);
        // Register the Deferred Register to the mod event bus so items get registered
        ITEMS.register(modEventBus);
        // Register the Deferred Register to the mod event bus so tabs get registered
        CREATIVE_MODE_TABS.register(modEventBus);
        // Register ourselves for server and other game events we are interested in.
        // Note that this is necessary if and only if we want *this* class (EnderLocator) to respond directly to events.
        // Do not add this line if there are no @SubscribeEvent-annotated functions in this class, like onServerStarting() below.
        NeoForge.EVENT_BUS.register(this);

        // Register the item to a creative tab
        modEventBus.addListener(this::addCreative);
        ModLootModifiers.register(modEventBus);
        // Register our mod's ModConfigSpec so that FML can create and load the config file for us
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        // Some common setup code
        LOGGER.info("HELLO FROM COMMON SETUP");

        if (Config.LOG_DIRT_BLOCK.getAsBoolean()) {
            LOGGER.info("DIRT BLOCK >> {}", BuiltInRegistries.BLOCK.getKey(Blocks.DIRT));
        }

        LOGGER.info("{}{}", Config.MAGIC_NUMBER_INTRODUCTION.get(), Config.MAGIC_NUMBER.getAsInt());

        Config.ITEM_STRINGS.get().forEach((item) -> LOGGER.info("ITEM >> {}", item));
    }

    // Add the example block item to the building blocks tab
    private void addCreative(BuildCreativeModeTabContentsEvent event) {

    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        // Do something when the server starts
        LOGGER.info("HELLO from server starting");
    }
}
