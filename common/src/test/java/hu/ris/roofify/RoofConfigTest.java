package hu.ris.roofify;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class RoofConfigTest {
    @TempDir Path directory;

    @Test
    void loadsExistingFileBeforeSavingAndRetainsEverySetting() throws IOException {
        Path file = directory.resolve("roofify.yaml");
        String legacy = """
                enabled: false
                include_roof_level: true
                render_mode: COUNT_BEDROCKS
                render_interval: 6
                render_distance_horizontal: 12
                render_distance_vertical: 9
                """;
        Files.writeString(file, legacy);
        RoofConfig config = RoofConfig.load(directory);
        assertEquals(legacy, Files.readString(file));
        assertEquals(RenderMode.COUNT_BEDROCKS, config.mode());
        assertFalse(config.enabled());
        config.cycleMode();

        RoofConfig reloaded = RoofConfig.load(directory);
        assertEquals(RenderMode.COUNT_BEDROCKS_BREAK, reloaded.mode());
        assertFalse(reloaded.enabled());
        assertTrue(reloaded.includeRoof());
        assertEquals(6, reloaded.interval());
        assertEquals(12, reloaded.horizontalRadius());
        assertEquals(9, reloaded.verticalRadius());
    }

    @Test
    void invalidValuesDoNotDiscardOtherOptionsOrAllowUnboundedScans() throws IOException {
        Files.writeString(directory.resolve("roofify.yaml"), """
                render_mode: invalid
                render_distance_horizontal: 999999
                render_distance_vertical: -1
                render_interval: 0
                enabled: false # previously disabled
                """);
        RoofConfig config = RoofConfig.load(directory);
        assertEquals(RenderMode.CHECKMARK, config.mode());
        assertFalse(config.enabled());
        assertEquals(RoofConfig.MAX_RADIUS, config.horizontalRadius());
        assertEquals(RoofConfig.MIN_RADIUS, config.verticalRadius());
        assertEquals(1, config.interval());
    }
}
