package hu.ris.roofify;

import java.util.ArrayList;
import java.util.List;

public final class RoofScanner {
    public static final int ROOF_Y = 127;
    private static final int LOWEST_BEDROCK_Y = 123;

    private RoofScanner() {}

    @FunctionalInterface
    public interface BedrockLookup {
        boolean isBedrock(int x, int y, int z);
    }

    public static List<RoofLabel> scan(int playerX, int playerY, int playerZ,
                                       RoofConfig config, BedrockLookup blocks) {
        int dy = ROOF_Y - playerY;
        if (playerY < 125 || Math.abs(dy) > config.verticalRadius()) return List.of();

        int radius = config.horizontalRadius();
        double distanceLimit = radius * radius * 1.5 - dy * dy;
        int firstY = config.includeRoof() ? ROOF_Y : ROOF_Y - 1;
        int depth = firstY - LOWEST_BEDROCK_Y + 1;
        String[] texts = new String[1 << depth];
        var labels = new ArrayList<RoofLabel>();
        for (int dx = -radius; dx <= radius; dx++) {
            for (int dz = -radius; dz <= radius; dz++) {
                if (dx * dx + dz * dz > distanceLimit) continue;
                int x = playerX + dx;
                int z = playerZ + dz;
                if (!blocks.isBedrock(x, ROOF_Y, z)) continue;

                int column = config.includeRoof() ? 1 : 0;
                for (int y = ROOF_Y - 1; y >= LOWEST_BEDROCK_Y; y--) {
                    if (blocks.isBedrock(x, y, z)) column |= 1 << (firstY - y);
                }
                if (texts[column] == null) texts[column] = config.mode().format(column, depth);
                labels.add(new RoofLabel(x, z, texts[column], config.mode().scale()));
            }
        }
        return List.copyOf(labels);
    }
}
