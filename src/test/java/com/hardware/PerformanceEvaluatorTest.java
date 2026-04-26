package com.hardware;

import com.hardware.evaluator.HardwarePresets;
import com.hardware.evaluator.PerformanceEvaluator;
import com.hardware.settings.GameGenre;
import com.hardware.settings.GraphicsSettings;
import com.hardware.settings.Resolution;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PerformanceEvaluatorTest {

    @Test
    void compositeScore_enthusiastRig_shouldBeHigh() {
        PerformanceEvaluator e = HardwarePresets.enthusiastRig();
        assertTrue(e.compositeScore() >= 85, "Enthusiast rig should score >= 85");
    }

    @Test
    void compositeScore_budgetLaptop_shouldBeLow() {
        PerformanceEvaluator e = HardwarePresets.budgetLaptop();
        assertTrue(e.compositeScore() <= 50, "Budget laptop should score <= 50");
    }

    @Test
    void adjustedScore_4k_lowerThan_1080p() {
        PerformanceEvaluator e = HardwarePresets.highEndPC();
        int score4k   = e.adjustedScore(Resolution.RESOLUTION_4K,    GameGenre.FPS_ACTION);
        int score1080 = e.adjustedScore(Resolution.RESOLUTION_1080P, GameGenre.FPS_ACTION);
        assertTrue(score4k < score1080, "4K should yield a lower adjusted score than 1080p");
    }

    @Test
    void recommend_enthusiast_shouldEnableRayTracing() {
        PerformanceEvaluator e = HardwarePresets.enthusiastRig();
        GraphicsSettings s = e.recommend(Resolution.RESOLUTION_1440P, GameGenre.FPS_ACTION, 60);
        assertTrue(s.isRayTracingEnabled(), "Enthusiast rig should have RT enabled");
    }

    @Test
    void recommend_budget_shouldDisableRayTracing() {
        PerformanceEvaluator e = HardwarePresets.budgetLaptop();
        GraphicsSettings s = e.recommend(Resolution.RESOLUTION_1080P, GameGenre.FPS_ACTION, 60);
        assertFalse(s.isRayTracingEnabled(), "Budget laptop should not enable RT");
    }

    @Test
    void estimatedFPS_shouldBePositive() {
        PerformanceEvaluator e = HardwarePresets.midRangePC();
        int adj = e.adjustedScore(Resolution.RESOLUTION_1080P, GameGenre.INDIE_2D);
        assertTrue(e.estimateFPS(adj, 60) > 0, "FPS estimate must be positive");
    }
}
