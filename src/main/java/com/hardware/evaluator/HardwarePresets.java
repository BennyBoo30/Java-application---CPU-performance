package com.hardware.evaluator;

import com.hardware.model.CPU;
import com.hardware.model.GPU;
import com.hardware.model.RAM;

/**
 * Factory class providing preset hardware configurations.
 * Covers budget → enthusiast device tiers.
 */
public final class HardwarePresets {

    private HardwarePresets() {}

    // ---- GPUs ----

    public static GPU rtx4090()       { return new GPU("NVIDIA RTX 4090",      98, 24, true, true); }
    public static GPU rtx4080Super()  { return new GPU("NVIDIA RTX 4080 Super", 88, 16, true, true); }
    public static GPU rtx4070Ti()     { return new GPU("NVIDIA RTX 4070 Ti",   78, 12, true, true); }
    public static GPU rx7900xtx()     { return new GPU("AMD RX 7900 XTX",      70, 24, true, false); }
    public static GPU rtx4070()       { return new GPU("NVIDIA RTX 4070",      62, 12, true, true); }
    public static GPU rx7800xt()      { return new GPU("AMD RX 7800 XT",       54,  16, true, false); }
    public static GPU rtx3060Ti()     { return new GPU("NVIDIA RTX 3060 Ti",   44,  8, true, true); }
    public static GPU rx6700xt()      { return new GPU("AMD RX 6700 XT",       34, 12, true, false); }
    public static GPU rtx3060()       { return new GPU("NVIDIA RTX 3060",      24, 12, true, true); }

    // ---- CPUs ----

    public static CPU i9_14900k()   { return new CPU("Intel Core i9-14900K",  96, 24, 3.2); }
    public static CPU i7_14700k()   { return new CPU("Intel Core i7-14700K",  88, 20, 3.4); }
    public static CPU r9_7900x()    { return new CPU("AMD Ryzen 9 7900X",     82, 12, 4.7); }
    public static CPU i5_13600k()   { return new CPU("Intel Core i5-13600K",  74, 14, 3.5); }
    public static CPU r5_7600x()    { return new CPU("AMD Ryzen 5 7600X",     65,  6, 4.7); }
    public static CPU i5_12400()    { return new CPU("Intel Core i5-12400",   52,  6, 2.5); }
    public static CPU r5_5600()     { return new CPU("AMD Ryzen 5 5600",      40,  6, 3.5); }

    // ---- RAM ----

    public static RAM ddr5_64gb()   { return new RAM("64 GB DDR5", 100, 64, "DDR5"); }
    public static RAM ddr5_32gb()   { return new RAM("32 GB DDR5",  85, 32, "DDR5"); }
    public static RAM ddr4_32gb()   { return new RAM("32 GB DDR4",  70, 32, "DDR4"); }
    public static RAM ddr5_16gb()   { return new RAM("16 GB DDR5",  60, 16, "DDR5"); }
    public static RAM ddr4_16gb()   { return new RAM("16 GB DDR4",  45, 16, "DDR4"); }
    public static RAM ddr4_8gb()    { return new RAM("8 GB DDR4",   25,  8, "DDR4"); }

    // ---- Preset Device Builds ----

    public static PerformanceEvaluator budgetLaptop() {
        return new PerformanceEvaluator("Budget Laptop", rtx3060(), r5_5600(), ddr4_8gb());
    }

    public static PerformanceEvaluator midRangePC() {
        return new PerformanceEvaluator("Mid-Range PC", rx7800xt(), i5_13600k(), ddr4_16gb());
    }

    public static PerformanceEvaluator highEndPC() {
        return new PerformanceEvaluator("High-End PC", rtx4080Super(), i7_14700k(), ddr5_32gb());
    }

    public static PerformanceEvaluator enthusiastRig() {
        return new PerformanceEvaluator("Enthusiast Rig", rtx4090(), i9_14900k(), ddr5_64gb());
    }
}
