package com.hardware.model;

/**
 * Abstract base class representing any hardware component.
 * Follows the Template Method pattern for performance evaluation.
 */
public abstract class HardwareProfile {

    protected String name;
    protected int performanceScore; // 0–100

    public HardwareProfile(String name, int performanceScore) {
        if (performanceScore < 0 || performanceScore > 100) {
            throw new IllegalArgumentException("Performance score must be between 0 and 100.");
        }
        this.name = name;
        this.performanceScore = performanceScore;
    }

    /** Evaluate and return the component's performance score. */
    public abstract int evaluate();

    /** Return a human-readable tier label based on score. */
    public abstract String getTier();

    public String getName() { return name; }
    public int getPerformanceScore() { return performanceScore; }

    @Override
    public String toString() {
        return String.format("%s [%s] (score: %d)", name, getTier(), performanceScore);
    }
}
