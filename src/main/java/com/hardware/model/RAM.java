package com.hardware.model;

/**
 * Represents system RAM.
 * Capacity and generation (DDR4/DDR5) affect the score.
 */
public class RAM extends HardwareProfile {

    private final int capacityGB;
    private final String generation; // DDR4, DDR5

    public RAM(String name, int score, int capacityGB, String generation) {
        super(name, score);
        this.capacityGB = capacityGB;
        this.generation = generation;
    }

    @Override
    public int evaluate() {
        return performanceScore;
    }

    @Override
    public String getTier() {
        if (performanceScore >= 85) return "Ultra";
        if (performanceScore >= 65) return "High";
        if (performanceScore >= 45) return "Medium";
        return "Low";
    }

    public int getCapacityGB()  { return capacityGB; }
    public String getGeneration() { return generation; }

    @Override
    public String toString() {
        return super.toString() + String.format(
            " | Capacity: %d GB | Gen: %s", capacityGB, generation
        );
    }
}
