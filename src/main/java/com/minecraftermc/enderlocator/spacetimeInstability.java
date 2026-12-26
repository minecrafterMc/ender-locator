package com.minecraftermc.enderlocator;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.server.ServerLifecycleHooks;
import org.intellij.lang.annotations.Identifier;
import org.jetbrains.annotations.NotNull;

import java.util.Dictionary;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;

public class spacetimeInstability extends SavedData {
    public static final int squareSize = 1000;
    public static final String name = "minecraftermc.EnderLocator.spacetimeinstability";
    public static final int dataVersion = 1;
    public static final Factory<spacetimeInstability> FACTORY = new Factory<>(spacetimeInstability::new,spacetimeInstability::load);
    private Map<String,Integer> stability = new HashMap<>();
    public boolean endPortalEnabled = true;


    public static spacetimeInstability createOverworld(){
        return create(ServerLifecycleHooks.getCurrentServer().getLevel(ServerLevel.OVERWORLD));
    }
    public static spacetimeInstability create(ServerLevel level){
        return level.getDataStorage().computeIfAbsent(FACTORY,name);
    }
    public static spacetimeInstability create(Level level){
        if (level instanceof ServerLevel serverLevel)
            return create(serverLevel);
        else
            throw new IllegalArgumentException("provided level is not a ServerLevel");
    }
    @Override
    public @NotNull CompoundTag save(@NotNull CompoundTag compoundTag, HolderLookup.@NotNull Provider provider) {
        stability.forEach(new BiConsumer<String, Integer>() {
            @Override
            public void accept(String s, Integer integer) {
                compoundTag.putInt(s,integer);
            }
        });
        compoundTag.putBoolean("endPortalEnabled",endPortalEnabled);
        compoundTag.putInt("dataVersion",dataVersion);
        return compoundTag;
    }

    public static spacetimeInstability load(CompoundTag tag, HolderLookup.Provider lookupProvider){
        spacetimeInstability data = new spacetimeInstability();
        if (tag.contains("dataVersion") && tag.getInt("dataVersion") == dataVersion){
            Object[] keys = tag.getAllKeys().toArray();
            for (int i = 0; i < keys.length; i++) {
                data.stability.put((String)keys[i],tag.getInt((String)keys[i]));
            }
        }
        data.endPortalEnabled = tag.getBoolean("endPortalEnabled");
        return data;
    }
    public static void destablilize(Vec3 position, ServerLevel serverLevel, int amount){
        spacetimeInstability instability = create(serverLevel);
        instability.destabilize(position,amount);
    }
    public static void destablilize(BlockPos position, ServerLevel serverLevel, int amount){
        spacetimeInstability instability = create(serverLevel);
        instability.destabilize(position,amount);
    }
    public static void destablilize(BlockPos position, Level level, int amount){
        if (!level.isClientSide()){
            if (level instanceof ServerLevel){
                spacetimeInstability instability = create((ServerLevel)level);
                instability.destabilize(position,amount);
            }
            else{
                throw new IllegalArgumentException("provided level is not a ServerLevel");
            }
        }
    }
    public static void destablilize(Vec3 position, Level level, int amount){
        if (level instanceof ServerLevel){
            spacetimeInstability instability = create((ServerLevel)level);
            instability.destabilize(position,amount);
        }
        else{
            throw new IllegalArgumentException("provided level is not a ServerLevel");
        }
    }
    public static int getStability(Vec3 position, ServerLevel serverLevel){
        spacetimeInstability instability = create(serverLevel);
        return instability.getStability(position);
    }
    public void destabilize(Vec3 position, int amount){
        String squareId = getSquareX(position.x) + "-" + getSquareZ(position.z);
        if (!stability.containsKey(squareId)){
            initSquare(squareId);
        }
        if (stability.get(squareId) + amount > 0)
            stability.put(squareId,stability.get(squareId)+amount);
        else
            stability.put(squareId,0);
        setDirty();
    }
    public void destabilize(BlockPos position, int amount){
        destabilize(new Vec3(position.getX(),position.getY(),position.getZ()),amount);
    }
    public int getStability(Vec3 position){
        String squareId = getSquareX((int)position.x) + "-" + getSquareZ((int)position.z);
        if (!stability.containsKey(squareId)){
            initSquare(squareId);
        }
        return stability.get(squareId);
    }
    private void initSquare(String id){
        stability.put(id, Mth.nextInt(RandomSource.create(),400,800));
        setDirty();
    }
    public static int getSquareX(double x){
        if (x < 0.0)
            return (int)(x - (x % squareSize)) / squareSize - 1;
        else
            return (int)(x - (x % squareSize)) / squareSize + 1;
    }
    public static int getSquareZ(double z){
        if (z < 0.0)
            return (int)(z - (z % squareSize)) / squareSize - 1;
        else
            return (int)(z - (z % squareSize)) / squareSize + 1;
    }

}
