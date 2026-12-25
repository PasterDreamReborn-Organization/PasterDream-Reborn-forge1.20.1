package com.pasterdream.pasterdreammod.world.block.planet.dyedreamplanet.gardendecode;

import net.minecraft.world.level.block.Block;

import java.util.function.Supplier;

public record GenericPattern(int dx, int dy, int dz, Supplier<Block> block){}
