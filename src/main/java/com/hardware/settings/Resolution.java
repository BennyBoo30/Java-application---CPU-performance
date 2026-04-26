package com.hardware.settings;

/**
 * Common display resolutions and their relative GPU demand multipliers.
 */
public enum Resolution {
    RESOLUTION_900P ("900p  (1600x900)",  1.10),
    RESOLUTION_1080P("1080p (1920x1080)", 1.00),
    RESOLUTION_1440P("1440p (2560x1440)", 0.88),
    RESOLUTION_4K   ("4K    (3840x2160)", 0.75);

    private final String label;
    private final double demandMultiplier; // Lower = harder

    Resolution(String label, double demandMultiplier) {
        this.label            = label;
        this.demandMultiplier = demandMultiplier;
    }

    public String getLabel()            { return label; }
    public double getDemandMultiplier() { return demandMultiplier; }

    @Override
    public String toString() { return label; }
}
