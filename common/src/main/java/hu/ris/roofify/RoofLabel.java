package hu.ris.roofify;

/** Billboard centered over the bedrock block at (x, 127, z). */
public record RoofLabel(int x, int z, String text, float scale) {}
