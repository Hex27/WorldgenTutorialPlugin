package org.worldgentutorial.main;

import java.util.Random;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.TreeType;
import org.bukkit.block.Biome;
import org.bukkit.generator.BlockPopulator;
import org.bukkit.generator.LimitedRegion;
import org.bukkit.generator.WorldInfo;

public class WorldGenTutorialBlockPopulator extends BlockPopulator {
	
	/**
	 * There is a deprecated populate method inside BlockPopulator
	 * DO NOT USE THAT ONE UNLESS YOU INTENTIONALLY WANT TO. It is the
	 * old blockpopulator and it will cause cascading problems.
	 * 
	 * This method generally gives you a 3x3 chunk region to work with, with
	 * chunkX and chunkZ being the center chunk in the region.
	 * 
	 * DO NOT exceed this region, you'll get undefined behaviour/errors.
	 */
	@Override
	public void populate(WorldInfo worldInfo, Random random, int chunkX, int chunkZ, LimitedRegion limitedRegion) {
		//The bukkit tutorial uses world.generateTree. YOU CANNOT USE THIS METHOD HERE ANYMORE.
		//Use limitedRegion.generateTree instead!
		
		//This generates one tree per chunk
		int rawRandomX = chunkX*16 + random.nextInt(16);
		int rawRandomZ = chunkZ*16 + random.nextInt(16);
		
		//Only generate trees on grass blocks
		int y = getHighestGrassBlock(worldInfo, limitedRegion, rawRandomX, rawRandomZ);
		if(y != worldInfo.getMinHeight())
			limitedRegion.generateTree(new Location(null,rawRandomX,y+1,rawRandomZ), random, TreeType.TREE);
		
		//Toss in some grass
		for(int rawX = chunkX*16; rawX < chunkX*16+16; rawX++)
        	for(int rawZ = chunkZ*16; rawZ < chunkZ*16+16; rawZ++)
			{
                var biome = limitedRegion.getBiome(rawX, 50, rawZ);
        		//A one in 6 chance
        		if(random.nextInt(6) == 0 && biome == Biome.PLAINS) {
        			y = getHighestGrassBlock(worldInfo, limitedRegion, rawX, rawZ);
        			if(y != worldInfo.getMinHeight())
        				limitedRegion.setType(rawX,  y+1, rawZ, Material.SHORT_GRASS);
        		}
			}
	}
	
	//Iterates from highest max height to the first grass block below.
	private int getHighestGrassBlock(WorldInfo worldInfo, LimitedRegion limitedRegion, int rawX, int rawZ) {
		for(int y = worldInfo.getMaxHeight()-1; y > worldInfo.getMinHeight(); y--) {
			if(limitedRegion.getType(rawX, y, rawZ) == Material.GRASS_BLOCK)
				return y;
		}
		return worldInfo.getMinHeight();
	}
}
