package kaptainwutax.seedcrackerX.render;

import com.seedfinding.mccore.pos.BPos;
import com.seedfinding.mccore.pos.CPos;
import com.seedfinding.mccore.version.MCVersion;
import com.seedfinding.mccore.state.Dimension;
import com.seedfinding.mcterrain.TerrainGenerator;
import com.seedfinding.mcfeature.decorator.ore.DiamondOre;
import com.seedfinding.mcfeature.decorator.ore.GoldOre;
import com.seedfinding.mcfeature.decorator.ore.AncientDebris;
import kaptainwutax.seedcrackerX.SeedCracker;

import java.util.ArrayList;
import java.util.List;

public class OreESP {
    private static final List<BPos> ORE_LOCATIONS = new ArrayList<>();
    private static long lastSeed = -1;

    public static void render() {
    }

    public static void update(BPos playerPos, Dimension dimension, MCVersion version) {
        if (SeedCracker.get().getDataStorage().hashedSeedData == null) return;
        
        long seed = SeedCracker.get().getDataStorage().hashedSeedData.getHashedSeed();
        
        if (seed == 0) return;

        if (seed != lastSeed) {
            ORE_LOCATIONS.clear();
            lastSeed = seed;
        }

        ORE_LOCATIONS.clear();
        CPos chunkPos = playerPos.toChunkPos();
        TerrainGenerator generator = TerrainGenerator.of(dimension, version, seed);

        for (int x = -1; x <= 1; x++) {
            for (int z = -1; z <= 1; z++) {
                CPos currentChunk = new CPos(chunkPos.getX() + x, chunkPos.getZ() + z);
                
                if (dimension == Dimension.OVERWORLD) {
                    new DiamondOre(version).generate(generator, currentChunk).forEach(ORE_LOCATIONS::add);
                    new GoldOre(version).generate(generator, currentChunk).forEach(ORE_LOCATIONS::add);
                } else if (dimension == Dimension.NETHER) {
                    new AncientDebris(version).generate(generator, currentChunk).forEach(ORE_LOCATIONS::add);
                }
            }
        }
    }
}
