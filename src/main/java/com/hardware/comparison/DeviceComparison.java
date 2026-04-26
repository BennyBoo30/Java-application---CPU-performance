package com.hardware.comparison;

import com.hardware.evaluator.PerformanceEvaluator;
import com.hardware.settings.GameGenre;
import com.hardware.settings.Resolution;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Compares multiple {@link PerformanceEvaluator} instances (devices)
 * and ranks them by composite score.
 *
 * <p>Demonstrates Java Streams, Comparators, and multi-device OOP design.</p>
 */
public class DeviceComparison {

    private final List<PerformanceEvaluator> devices = new ArrayList<>();

    /** Add a device to the comparison pool. */
    public DeviceComparison addDevice(PerformanceEvaluator evaluator) {
        devices.add(evaluator);
        return this; // fluent API
    }

    /** Return the device with the highest composite score. */
    public PerformanceEvaluator getBestDevice() {
        return devices.stream()
            .max(Comparator.comparingInt(PerformanceEvaluator::compositeScore))
            .orElseThrow(() -> new IllegalStateException("No devices added to comparison."));
    }

    /**
     * Return all devices sorted by composite score (descending),
     * mapped as deviceName → score.
     */
    public LinkedHashMap<String, Integer> rankAll() {
        return devices.stream()
            .sorted(Comparator.comparingInt(PerformanceEvaluator::compositeScore).reversed())
            .collect(Collectors.toMap(
                PerformanceEvaluator::getDeviceName,
                PerformanceEvaluator::compositeScore,
                (a, b) -> a,
                LinkedHashMap::new
            ));
    }

    /**
     * Print a formatted comparison report to stdout.
     */
    public void printReport(Resolution resolution, GameGenre genre, int targetFps) {
        System.out.println("=".repeat(60));
        System.out.printf("  MULTI-DEVICE COMPARISON — %s | %s%n", resolution, genre);
        System.out.println("=".repeat(60));

        LinkedHashMap<String, Integer> ranked = rankAll();
        String best = getBestDevice().getDeviceName();
        int rank = 1;

        for (PerformanceEvaluator e : devices.stream()
            .sorted(Comparator.comparingInt(PerformanceEvaluator::compositeScore).reversed())
            .collect(Collectors.toList())) {

            int adj = e.adjustedScore(resolution, genre);
            int fps = e.estimateFPS(adj, targetFps);
            String star = e.getDeviceName().equals(best) ? " ★ BEST" : "";

            System.out.printf("%n  #%d  %s%s%n", rank++, e.getDeviceName(), star);
            System.out.printf("      Composite Score : %d/100%n", e.compositeScore());
            System.out.printf("      Adjusted Score  : %d/100%n", adj);
            System.out.printf("      Estimated FPS   : %d fps%n", fps);
            System.out.printf("      GPU             : %s%n", e.getGpu().getName());
            System.out.printf("      CPU             : %s%n", e.getCpu().getName());
            System.out.printf("      RAM             : %s%n", e.getRam().getName());
        }

        System.out.println("\n" + "=".repeat(60));
    }

    public List<PerformanceEvaluator> getDevices() {
        return Collections.unmodifiableList(devices);
    }
}
