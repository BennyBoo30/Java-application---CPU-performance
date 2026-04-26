# Hardware Performance Evaluator

A Java OOP application that evaluates PC hardware configurations and recommends optimal graphics settings for gaming. Supports multi-device comparisons, custom hardware input, and preset device profiles.

---

## Features

- **OOP Architecture** — Abstract base class `HardwareProfile` extended by `GPU`, `CPU`, and `RAM`
- **Weighted Scoring** — Composite score formula: GPU 55% · CPU 30% · RAM 15%
- **Smart Recommendations** — 7 graphics settings tuned per score: shadows, textures, AA, ray tracing, AO, GI, draw distance
- **Multi-Device Comparison** — Rank multiple builds side-by-side using Java Streams and Comparators
- **Builder Pattern** — `GraphicsSettings` uses a clean immutable Builder
- **Factory Class** — `HardwarePresets` provides ready-made GPU/CPU/RAM configs
- **Interactive CLI** — Menu-driven interface for preset, custom, or comparison modes
- **JUnit 5 Tests** — Unit tests covering scoring logic and recommendation correctness

---

## Project Structure

```
HardwarePerformanceEvaluator/
├── pom.xml
├── README.md
├── .gitignore
└── src/
    ├── main/java/com/hardware/
    │   ├── Main.java                        ← Entry point
    │   ├── model/
    │   │   ├── HardwareProfile.java         ← Abstract base class
    │   │   ├── GPU.java
    │   │   ├── CPU.java
    │   │   └── RAM.java
    │   ├── evaluator/
    │   │   ├── PerformanceEvaluator.java    ← Core scoring + recommendation engine
    │   │   └── HardwarePresets.java         ← Factory for preset builds
    │   ├── settings/
    │   │   ├── GraphicsSettings.java        ← Immutable value object (Builder pattern)
    │   │   ├── Resolution.java              ← Enum with demand multipliers
    │   │   └── GameGenre.java               ← Enum with load multipliers
    │   ├── comparison/
    │   │   └── DeviceComparison.java        ← Multi-device ranking via Streams
    │   └── ui/
    │       └── CLI.java                     ← Interactive CLI interface
    └── test/java/com/hardware/
        └── PerformanceEvaluatorTest.java    ← JUnit 5 tests
```

---

## Requirements

| Tool   | Version  |
|--------|----------|
| Java   | 21+      |
| Maven  | 3.8+     |

Verify with:
```bash
java -version
mvn -version
```

---

## Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/YOUR_USERNAME/HardwarePerformanceEvaluator.git
cd HardwarePerformanceEvaluator
```

### 2. Compile and run with Maven

```bash
mvn compile exec:java
```

### 3. Run tests

```bash
mvn test
```

### 4. Build a runnable JAR

```bash
mvn package
java -jar target/hardware-performance-evaluator-1.0.0-jar-with-dependencies.jar
```

---

## Running Without Maven (plain javac)

```bash
# Compile all sources
find src/main -name "*.java" | xargs javac -d out

# Run
java -cp out com.hardware.Main
```

---

## CLI Walkthrough

```
╔══════════════════════════════════════════════════════════╗
║        Hardware Performance Evaluator  v1.0              ║
║        Java OOP Edition — Graphics Settings Advisor      ║
╚══════════════════════════════════════════════════════════╝

Choose mode:
  1. Use preset device profiles
  2. Enter custom hardware
  3. Multi-device comparison (presets)

> 1

Select a preset device:
  1. Budget Laptop
  2. Mid-Range PC
  3. High-End PC
  4. Enthusiast Rig

> 3

Target resolution:
  1. 900p  (1600x900)
  2. 1080p (1920x1080)
  3. 1440p (2560x1440)
  4. 4K    (3840x2160)

> 3

...

GraphicsSettings {
  Resolution        : 1440p (2560x1440)
  Shadow Quality    : Ultra
  Texture Quality   : Ultra
  Anti-Aliasing     : TAA + DLSS
  Ambient Occlusion : HBAO+
  Global Illumination: Lumen / Full RT
  Draw Distance     : Ultra
  Ray Tracing       : Enabled
  VSync             : Enabled
  Estimated FPS     : 140
}
```

---

## OOP Design Highlights

### Inheritance & Polymorphism

```java
// Abstract base class
public abstract class HardwareProfile {
    public abstract int evaluate();
    public abstract String getTier();
}

// Concrete subclass
public class GPU extends HardwareProfile {
    @Override public int evaluate() { return performanceScore; }
    @Override public String getTier() { ... }
}
```

### Builder Pattern

```java
GraphicsSettings settings = new GraphicsSettings.Builder()
    .resolution(Resolution.RESOLUTION_1440P)
    .shadowQuality("Ultra")
    .rayTracing(true)
    .build();
```

### Java Streams for Multi-Device Ranking

```java
devices.stream()
    .sorted(Comparator.comparingInt(PerformanceEvaluator::compositeScore).reversed())
    .collect(Collectors.toMap(...));
```

---

## Extending the Project

- **Add a new GPU** → `HardwarePresets.java` — call `new GPU(name, score, vram, rt, dlss)`
- **Add a new setting** → `GraphicsSettings.Builder` — add field + builder method + logic in `PerformanceEvaluator.recommend()`
- **Add a new resolution** → `Resolution.java` enum — add entry with appropriate demand multiplier
- **Add a Swing/JavaFX GUI** → Replace `CLI.run()` in `Main.java` with your UI entry point

---

## License

MIT License. Free to use, modify, and distribute.
