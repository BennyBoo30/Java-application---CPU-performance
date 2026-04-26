package com.hardware.ui;

import com.hardware.comparison.DeviceComparison;
import com.hardware.evaluator.HardwarePresets;
import com.hardware.evaluator.PerformanceEvaluator;
import com.hardware.model.CPU;
import com.hardware.model.GPU;
import com.hardware.model.RAM;
import com.hardware.settings.GameGenre;
import com.hardware.settings.GraphicsSettings;
import com.hardware.settings.Resolution;

import java.util.Scanner;

/**
 * Interactive command-line interface for the Hardware Performance Evaluator.
 * Guides users through hardware selection and prints recommendations.
 */
public class CLI {

    private static final Scanner sc = new Scanner(System.in);

    public static void run() {
        printBanner();

        System.out.println("Choose mode:");
        System.out.println("  1. Use preset device profiles");
        System.out.println("  2. Enter custom hardware");
        System.out.println("  3. Multi-device comparison (presets)");
        System.out.print("\n> ");
        int mode = readInt(1, 3);

        Resolution res   = pickResolution();
        GameGenre  genre = pickGenre();

        if (mode == 1) {
            PerformanceEvaluator e = pickPreset();
            printSingleResult(e, res, genre);
        } else if (mode == 2) {
            PerformanceEvaluator e = buildCustom();
            printSingleResult(e, res, genre);
        } else {
            runComparison(res, genre);
        }
    }

    // ---- Menus ----

    private static PerformanceEvaluator pickPreset() {
        System.out.println("\nSelect a preset device:");
        System.out.println("  1. Budget Laptop");
        System.out.println("  2. Mid-Range PC");
        System.out.println("  3. High-End PC");
        System.out.println("  4. Enthusiast Rig");
        System.out.print("> ");
        int c = readInt(1, 4);
        return switch (c) {
            case 1  -> HardwarePresets.budgetLaptop();
            case 2  -> HardwarePresets.midRangePC();
            case 3  -> HardwarePresets.highEndPC();
            default -> HardwarePresets.enthusiastRig();
        };
    }

    private static Resolution pickResolution() {
        System.out.println("\nTarget resolution:");
        Resolution[] vals = Resolution.values();
        for (int i = 0; i < vals.length; i++) {
            System.out.printf("  %d. %s%n", i + 1, vals[i]);
        }
        System.out.print("> ");
        return vals[readInt(1, vals.length) - 1];
    }

    private static GameGenre pickGenre() {
        System.out.println("\nGame genre:");
        GameGenre[] vals = GameGenre.values();
        for (int i = 0; i < vals.length; i++) {
            System.out.printf("  %d. %s%n", i + 1, vals[i]);
        }
        System.out.print("> ");
        return vals[readInt(1, vals.length) - 1];
    }

    private static PerformanceEvaluator buildCustom() {
        System.out.println("\n--- Custom GPU ---");
        System.out.print("  Name: "); String gpuName = sc.nextLine().trim();
        System.out.print("  Score (0-100): "); int gpuScore = readInt(0, 100);
        System.out.print("  VRAM (GB): ");     int vram     = readInt(1, 32);
        System.out.print("  Ray Tracing? (y/n): "); boolean rt = sc.nextLine().trim().equalsIgnoreCase("y");
        System.out.print("  DLSS? (y/n): ");         boolean dl = sc.nextLine().trim().equalsIgnoreCase("y");

        System.out.println("\n--- Custom CPU ---");
        System.out.print("  Name: ");        String cpuName  = sc.nextLine().trim();
        System.out.print("  Score (0-100): "); int cpuScore  = readInt(0, 100);
        System.out.print("  Core count: ");    int cores     = readInt(1, 64);
        System.out.print("  Base clock GHz: "); double clock = Double.parseDouble(sc.nextLine().trim());

        System.out.println("\n--- Custom RAM ---");
        System.out.print("  Name: ");          String ramName = sc.nextLine().trim();
        System.out.print("  Score (0-100): ");  int ramScore  = readInt(0, 100);
        System.out.print("  Capacity (GB): ");  int cap       = readInt(4, 256);
        System.out.print("  Generation (e.g. DDR5): "); String gen = sc.nextLine().trim();

        GPU g = new GPU(gpuName, gpuScore, vram, rt, dl);
        CPU c = new CPU(cpuName, cpuScore, cores, clock);
        RAM r = new RAM(ramName, ramScore, cap, gen);
        return new PerformanceEvaluator("Custom Build", g, c, r);
    }

    private static void runComparison(Resolution res, GameGenre genre) {
        DeviceComparison cmp = new DeviceComparison()
            .addDevice(HardwarePresets.budgetLaptop())
            .addDevice(HardwarePresets.midRangePC())
            .addDevice(HardwarePresets.highEndPC())
            .addDevice(HardwarePresets.enthusiastRig());
        cmp.printReport(res, genre, 60);
    }

    // ---- Output ----

    private static void printSingleResult(PerformanceEvaluator e, Resolution res, GameGenre genre) {
        System.out.println("\n" + "=".repeat(60));
        System.out.printf("  HARDWARE REPORT — %s%n", e.getDeviceName());
        System.out.println("=".repeat(60));
        System.out.println("\n  Hardware:");
        System.out.println("    GPU : " + e.getGpu());
        System.out.println("    CPU : " + e.getCpu());
        System.out.println("    RAM : " + e.getRam());
        System.out.printf("%n  Composite Score  : %d/100%n", e.compositeScore());
        System.out.printf("  Adjusted Score   : %d/100  (%s | %s)%n",
            e.adjustedScore(res, genre), res, genre);

        GraphicsSettings settings = e.recommend(res, genre, 60);
        System.out.println("\n" + settings);
        System.out.println("=".repeat(60));
    }

    private static void printBanner() {
        System.out.println("""
            ╔══════════════════════════════════════════════════════════╗
            ║        Hardware Performance Evaluator  v1.0              ║
            ║        Java OOP Edition — Graphics Settings Advisor      ║
            ╚══════════════════════════════════════════════════════════╝
            """);
    }

    private static int readInt(int min, int max) {
        while (true) {
            try {
                String line = sc.nextLine().trim();
                int v = Integer.parseInt(line);
                if (v >= min && v <= max) return v;
                System.out.printf("Enter a number between %d and %d: ", min, max);
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Try again: ");
            }
        }
    }
}
