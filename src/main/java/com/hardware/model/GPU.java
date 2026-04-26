package com.hardware.model;

/**
 * Represents a Graphics Processing Unit (GPU).
 * Includes VRAM capacity and ray-tracing capability flags.
 */
public class GPU extends HardwareProfile {

    private final int vramGB;
    private final boolean rayTracingSupport;
    private final boolean dlssSupport;

    public GPU(String name, int score, int vramGB, boolean rayTracingSupport, boolean dlssSupport) {
        super(name, score);
        this.vramGB = vramGB;
        this.rayTracingSupport = rayTracingSupport;
        this.dlssSupport = dlssSupport;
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

    public int getVramGB()             { return vramGB; }
    public boolean supportsRayTracing() { return rayTracingSupport; }
    public boolean supportsDLSS()       { return dlssSupport; }

    @Override
    public String toString() {
        return super.toString() + String.format(
            " | VRAM: %d GB | RT: %s | DLSS: %s",
            vramGB,
            rayTracingSupport ? "Yes" : "No",
            dlssSupport       ? "Yes" : "No"
        );
    }
}
