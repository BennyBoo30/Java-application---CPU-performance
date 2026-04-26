package com.hardware.settings;

/**
 * Immutable value object holding recommended graphics settings.
 * Built via the inner Builder class.
 */
public final class GraphicsSettings {

    private final String shadowQuality;
    private final String textureQuality;
    private final String antiAliasing;
    private final String ambientOcclusion;
    private final String globalIllumination;
    private final String drawDistance;
    private final boolean rayTracingEnabled;
    private final boolean vSyncEnabled;
    private final Resolution resolution;
    private final int estimatedFPS;

    private GraphicsSettings(Builder b) {
        this.shadowQuality       = b.shadowQuality;
        this.textureQuality      = b.textureQuality;
        this.antiAliasing        = b.antiAliasing;
        this.ambientOcclusion    = b.ambientOcclusion;
        this.globalIllumination  = b.globalIllumination;
        this.drawDistance        = b.drawDistance;
        this.rayTracingEnabled   = b.rayTracingEnabled;
        this.vSyncEnabled        = b.vSyncEnabled;
        this.resolution          = b.resolution;
        this.estimatedFPS        = b.estimatedFPS;
    }

    public String getShadowQuality()      { return shadowQuality; }
    public String getTextureQuality()     { return textureQuality; }
    public String getAntiAliasing()       { return antiAliasing; }
    public String getAmbientOcclusion()   { return ambientOcclusion; }
    public String getGlobalIllumination() { return globalIllumination; }
    public String getDrawDistance()       { return drawDistance; }
    public boolean isRayTracingEnabled()  { return rayTracingEnabled; }
    public boolean isVSyncEnabled()       { return vSyncEnabled; }
    public Resolution getResolution()     { return resolution; }
    public int getEstimatedFPS()          { return estimatedFPS; }

    @Override
    public String toString() {
        return String.format(
            "GraphicsSettings {\n" +
            "  Resolution        : %s\n" +
            "  Shadow Quality    : %s\n" +
            "  Texture Quality   : %s\n" +
            "  Anti-Aliasing     : %s\n" +
            "  Ambient Occlusion : %s\n" +
            "  Global Illumination: %s\n" +
            "  Draw Distance     : %s\n" +
            "  Ray Tracing       : %s\n" +
            "  VSync             : %s\n" +
            "  Estimated FPS     : %d\n" +
            "}",
            resolution, shadowQuality, textureQuality, antiAliasing,
            ambientOcclusion, globalIllumination, drawDistance,
            rayTracingEnabled ? "Enabled" : "Disabled",
            vSyncEnabled      ? "Enabled" : "Disabled",
            estimatedFPS
        );
    }

    // ---- Builder ----

    public static class Builder {
        private String shadowQuality      = "Medium";
        private String textureQuality     = "Medium";
        private String antiAliasing       = "FXAA";
        private String ambientOcclusion   = "SSAO";
        private String globalIllumination = "Off";
        private String drawDistance       = "Medium";
        private boolean rayTracingEnabled = false;
        private boolean vSyncEnabled      = false;
        private Resolution resolution     = Resolution.RESOLUTION_1080P;
        private int estimatedFPS          = 60;

        public Builder shadowQuality(String v)      { this.shadowQuality = v; return this; }
        public Builder textureQuality(String v)     { this.textureQuality = v; return this; }
        public Builder antiAliasing(String v)       { this.antiAliasing = v; return this; }
        public Builder ambientOcclusion(String v)   { this.ambientOcclusion = v; return this; }
        public Builder globalIllumination(String v) { this.globalIllumination = v; return this; }
        public Builder drawDistance(String v)       { this.drawDistance = v; return this; }
        public Builder rayTracing(boolean v)        { this.rayTracingEnabled = v; return this; }
        public Builder vSync(boolean v)             { this.vSyncEnabled = v; return this; }
        public Builder resolution(Resolution v)     { this.resolution = v; return this; }
        public Builder estimatedFPS(int v)          { this.estimatedFPS = v; return this; }

        public GraphicsSettings build() { return new GraphicsSettings(this); }
    }
}
