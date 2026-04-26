package com.hardware.evaluator;

import com.hardware.model.CPU;
import com.hardware.model.GPU;
import com.hardware.model.RAM;
import com.hardware.settings.GameGenre;
import com.hardware.settings.GraphicsSettings;
import com.hardware.settings.Resolution;

/**
 * Core evaluator that computes a weighted composite performance score
 * and produces tailored {@link GraphicsSettings} recommendations.
 *
 * <p>Scoring weights: GPU 55% | CPU 30% | RAM 15%</p>
 */
public class PerformanceEvaluator {

    private static final double WEIGHT_GPU = 0.55;
    private static final double WEIGHT_CPU = 0.30;
    private static final double WEIGHT_RAM = 0.15;

    private final GPU gpu;
    private final CPU cpu;
    private final RAM ram;
    private final String deviceName;

    public PerformanceEvaluator(String deviceName, GPU gpu, CPU cpu, RAM ram) {
        this.deviceName = deviceName;
        this.gpu = gpu;
        this.cpu = cpu;
        this.ram = ram;
    }

    /**
     * Computes the raw composite score (0–100) weighted across GPU, CPU, and RAM.
     */
    public int compositeScore() {
        return (int) Math.round(
            gpu.evaluate() * WEIGHT_GPU +
            cpu.evaluate() * WEIGHT_CPU +
            ram.evaluate() * WEIGHT_RAM
        );
    }

    /**
     * Computes an adjusted score factoring in resolution demand and game genre load.
     */
    public int adjustedScore(Resolution resolution, GameGenre genre) {
        double raw = compositeScore();
        return (int) Math.round(raw * resolution.getDemandMultiplier() * genre.getLoadMultiplier());
    }

    /**
     * Estimates FPS for a given adjusted score.
     */
    public int estimateFPS(int adjScore, int targetFpsHint) {
        int fps = (int) Math.round(adjScore * 1.4 + 20);
        return Math.min(fps, 240);
    }

    /**
     * Produces a full {@link GraphicsSettings} recommendation.
     */
    public GraphicsSettings recommend(Resolution resolution, GameGenre genre, int targetFps) {
        int score = adjustedScore(resolution, genre);
        int fps   = estimateFPS(score, targetFps);

        GraphicsSettings.Builder b = new GraphicsSettings.Builder()
            .resolution(resolution)
            .estimatedFPS(fps)
            .vSync(targetFps <= 60);

        // Shadow Quality
        b.shadowQuality(score >= 80 ? "Ultra" : score >= 62 ? "High" : score >= 45 ? "Medium" : "Low");

        // Texture Quality
        b.textureQuality(score >= 70 ? "Ultra" : score >= 52 ? "High" : score >= 35 ? "Medium" : "Low");

        // Anti-Aliasing
        if (score >= 75) {
            b.antiAliasing(gpu.supportsDLSS() ? "TAA + DLSS" : "TAA + FSR");
        } else if (score >= 55) {
            b.antiAliasing("TAA");
        } else if (score >= 35) {
            b.antiAliasing("FXAA");
        } else {
            b.antiAliasing("Off");
        }

        // Ambient Occlusion
        b.ambientOcclusion(score >= 65 ? "HBAO+" : score >= 45 ? "SSAO" : "Off");

        // Global Illumination
        b.globalIllumination(score >= 85 ? "Lumen / Full RT" : score >= 68 ? "Screen Space" : "Off");

        // Draw Distance
        b.drawDistance(score >= 75 ? "Ultra" : score >= 55 ? "High" : score >= 38 ? "Medium" : "Low");

        // Ray Tracing — only if GPU supports it and score is high enough
        b.rayTracing(gpu.supportsRayTracing() && score >= 82);

        return b.build();
    }

    public String getDeviceName() { return deviceName; }
    public GPU getGpu()           { return gpu; }
    public CPU getCpu()           { return cpu; }
    public RAM getRam()           { return ram; }

    @Override
    public String toString() {
        return String.format("[%s] Composite Score: %d/100", deviceName, compositeScore());
    }
}
