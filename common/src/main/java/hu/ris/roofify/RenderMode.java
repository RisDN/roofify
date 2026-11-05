package hu.ris.roofify;

import java.util.Locale;

public enum RenderMode {
    CHECKMARK(1f / 64),
    COUNT_BEDROCKS(1f / 32),
    COUNT_BEDROCKS_BREAK(1f / 32);

    private final float scale;

    RenderMode(float scale) {
        this.scale = scale;
    }

    public float scale() {
        return scale;
    }

    public String id() {
        return name().toLowerCase(Locale.ROOT);
    }

    public RenderMode next() {
        RenderMode[] modes = values();
        return modes[(ordinal() + 1) % modes.length];
    }

    // Bit zero is the first block shown, immediately below (or including) the roof.
    String format(int bedrock, int depth) {
        return switch (this) {
            case COUNT_BEDROCKS -> Integer.toString(Integer.bitCount(bedrock));
            case COUNT_BEDROCKS_BREAK -> Integer.toString(Integer.numberOfTrailingZeros(~bedrock));
            case CHECKMARK -> {
                StringBuilder text = new StringBuilder(depth * 3);
                for (int layer = 0; layer < depth; layer++) {
                    text.append((bedrock & (1 << layer)) == 0 ? "§a✔" : "§c✖");
                }
                yield text.toString();
            }
        };
    }
}
