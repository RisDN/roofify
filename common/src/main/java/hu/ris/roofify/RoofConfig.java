package hu.ris.roofify;

import java.io.IOException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Locale;

/** Reads the flat scalars written to roofify.yaml by Roofify 1.x. */
public final class RoofConfig {
    public static final int MIN_RADIUS = 4;
    public static final int MAX_RADIUS = 48;
    private static final System.Logger LOGGER = System.getLogger("roofify");

    private final Path file;
    private boolean enabled = true;
    private boolean includeRoof = false;
    private RenderMode mode = RenderMode.CHECKMARK;
    private int interval = 20;
    private int horizontal = 8;
    private int vertical = 4;
    private int revision;

    private RoofConfig(Path file) {
        this.file = file;
    }

    public static RoofConfig load(Path configDirectory) {
        RoofConfig config = new RoofConfig(configDirectory.resolve("roofify.yaml"));
        if (Files.notExists(config.file)) {
            config.save();
            return config;
        }
        try {
            for (String line : Files.readAllLines(config.file)) {
                config.readOption(line);
            }
        } catch (IOException e) {
            LOGGER.log(System.Logger.Level.WARNING, "Could not read " + config.file, e);
        }
        return config;
    }

    private void readOption(String line) {
        int colon = line.indexOf(':');
        if (colon < 0) return;
        String key = line.substring(0, colon).strip();
        String value = line.substring(colon + 1).split("#", 2)[0].strip();
        if (value.length() >= 2 && (value.startsWith("\"") && value.endsWith("\"")
                || value.startsWith("'") && value.endsWith("'"))) {
            value = value.substring(1, value.length() - 1);
        }
        try {
            switch (key) {
                case "enabled" -> enabled = parseBoolean(value);
                case "include_roof_level" -> includeRoof = parseBoolean(value);
                case "render_mode" -> mode = RenderMode.valueOf(value.toUpperCase(Locale.ROOT));
                case "render_interval" -> interval = Math.max(1, Integer.parseInt(value));
                case "render_distance_horizontal" -> horizontal = clampRadius(Integer.parseInt(value));
                case "render_distance_vertical" -> vertical = clampRadius(Integer.parseInt(value));
            }
        } catch (IllegalArgumentException e) {
            LOGGER.log(System.Logger.Level.WARNING, "Ignoring invalid Roofify option {0}: {1}", key, value);
        }
    }

    private static boolean parseBoolean(String value) {
        return switch (value.toLowerCase(Locale.ROOT)) {
            case "true" -> true;
            case "false" -> false;
            default -> throw new IllegalArgumentException(value);
        };
    }

    private static int clampRadius(int radius) {
        return Math.clamp(radius, MIN_RADIUS, MAX_RADIUS);
    }

    public boolean enabled() { return enabled; }
    public boolean includeRoof() { return includeRoof; }
    public RenderMode mode() { return mode; }
    public int interval() { return interval; }
    public int horizontalRadius() { return horizontal; }
    public int verticalRadius() { return vertical; }
    public int revision() { return revision; }

    public void toggleEnabled() {
        enabled = !enabled;
        save();
    }

    public void toggleRoof() {
        includeRoof = !includeRoof;
        save();
    }

    public void cycleMode() {
        mode = mode.next();
        save();
    }

    public void setHorizontalRadius(int value) {
        int radius = clampRadius(value);
        if (horizontal == radius) return;
        horizontal = radius;
        save();
    }

    public void setVerticalRadius(int value) {
        int radius = clampRadius(value);
        if (vertical == radius) return;
        vertical = radius;
        save();
    }

    private void save() {
        revision++;
        try {
            Files.createDirectories(file.getParent());
            Path temp = Files.createTempFile(file.getParent(), "roofify-", ".tmp");
            try {
                Files.writeString(temp, """
                        enabled: %s
                        include_roof_level: %s
                        render_mode: %s
                        render_interval: %d
                        render_distance_horizontal: %d
                        render_distance_vertical: %d
                        """.formatted(enabled, includeRoof, mode, interval, horizontal, vertical));
                try {
                    Files.move(temp, file, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
                } catch (AtomicMoveNotSupportedException e) {
                    Files.move(temp, file, StandardCopyOption.REPLACE_EXISTING);
                }
            } finally {
                Files.deleteIfExists(temp);
            }
        } catch (IOException e) {
            LOGGER.log(System.Logger.Level.WARNING, "Could not save " + file, e);
        }
    }
}
