package com.hardware;

import com.hardware.ui.CLI;

/**
 * Entry point for the Hardware Performance Evaluator.
 *
 * Run:
 *   javac -d out $(find src -name "*.java")
 *   java -cp out com.hardware.Main
 *
 * Or with Maven:
 *   mvn compile exec:java
 */
public class Main {
    public static void main(String[] args) {
        CLI.run();
    }
}
