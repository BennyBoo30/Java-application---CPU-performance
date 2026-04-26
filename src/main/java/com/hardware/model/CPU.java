package com.hardware.model;

/**
 * Represents a Central Processing Unit (CPU).
 * Core/thread count affects multi-threaded workloads.
 */
public class CPU extends HardwareProfile {

    private final int coreCount;
    private final double baseClockGHz;

    public CPU(String name, int score, int coreCount, double baseClockGHz) {
        super(name, score);
        this.coreCount    = coreCount;
        this.baseClockGHz = baseClockGHz;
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

    public int getCoreCount()       { return coreCount; }
    public double getBaseClockGHz() { return baseClockGHz; }

    @Override
    public String toString() {
        return super.toString() + String.format(
            " | Cores: %d | Base Clock: %.1f GHz", coreCount, baseClockGHz
        );
    }
}
