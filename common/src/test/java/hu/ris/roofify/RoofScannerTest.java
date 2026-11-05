package hu.ris.roofify;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RoofScannerTest {
    @TempDir Path directory;

    @Test
    void preservesLayerOrderColorsAndBothCountingModes() {
        var config = RoofConfig.load(directory);
        RoofScanner.BedrockLookup blocks = (x, y, z) -> x == -12 && z == 3
                && (y == 127 || y == 125 || y == 123);
        assertEquals(List.of(new RoofLabel(-12, 3, "§a✔§c✖§a✔§c✖", 1f / 64)),
                RoofScanner.scan(-12, 128, 3, config, blocks));
        config.cycleMode();
        assertEquals("2", RoofScanner.scan(-12, 128, 3, config, blocks).getFirst().text());
        config.cycleMode();
        assertEquals("0", RoofScanner.scan(-12, 128, 3, config, blocks).getFirst().text());
        config.toggleRoof();
        assertEquals("1", RoofScanner.scan(-12, 128, 3, config, blocks).getFirst().text());
        config.cycleMode();
        assertEquals("§c✖§a✔§c✖§a✔§c✖", RoofScanner.scan(-12, 128, 3, config, blocks).getFirst().text());
    }

    @Test
    void skipsMissingRoofAndRespectsDistanceLimits() {
        var config = RoofConfig.load(directory);
        config.setHorizontalRadius(4);
        RoofScanner.BedrockLookup blocks = (x, y, z) -> y < 127 || x == 4 && (z == 0 || z == 4);
        assertEquals(List.of(new RoofLabel(4, 0, "§c✖§c✖§c✖§c✖", 1f / 64)),
                RoofScanner.scan(0, 127, 0, config, blocks));

        RoofScanner.BedrockLookup unexpected = (x, y, z) -> fail("Out-of-range scan read block " + x + "," + y + "," + z);
        assertTrue(RoofScanner.scan(0, 124, 0, config, unexpected).isEmpty());
        assertTrue(RoofScanner.scan(0, 132, 0, config, unexpected).isEmpty());
    }
}
