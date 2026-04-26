package com.hardware.settings;

/**
 * Game genres with associated GPU load multipliers.
 */
public enum GameGenre {
    OPEN_WORLD ("Open World RPG",    0.85),
    FPS_ACTION ("FPS / Action",      1.00),
    INDIE_2D   ("Indie / 2D",        1.15),
    FLIGHT_SIM ("Flight Sim/Racing", 0.90);

    private final String label;
    private final double loadMultiplier; // Higher = less demanding on GPU

    GameGenre(String label, double loadMultiplier) {
        this.label          = label;
        this.loadMultiplier = loadMultiplier;
    }

    public String getLabel()          { return label; }
    public double getLoadMultiplier() { return loadMultiplier; }

    @Override
    public String toString() { return label; }
}
