package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.Test;

/**
 * Statement coverage tests for {@link ScoreEvaluator} (Issue #1).
 * Minimal set of test cases that executes every statement in ScoreEvaluator at least once.
 */
class ScoreEvaluatorStatementCoverageTest {

    private final ScoreEvaluator evaluator = new ScoreEvaluator();

    @Test
    void testNullScoresThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> evaluator.evaluateScores(null, false));
    }

    @Test
    void testExcellentWithBonusAndMixedScores() {
        // Covers loop iteration, score >= 50 (true), score < 50 (else),
        // bonusEnabled && passedCount > 0 (true), and total >= 100 ("EXCELLENT").
        assertEquals("EXCELLENT", evaluator.evaluateScores(new int[] {80, 40}, true));
    }

    @Test
    void testPassWithoutBonus() {
        // Covers total >= 50 ("PASS").
        assertEquals("PASS", evaluator.evaluateScores(new int[] {50}, false));
    }

    @Test
    void testFailWithoutBonus() {
        // Covers total < 50 ("FAIL").
        assertEquals("FAIL", evaluator.evaluateScores(new int[] {20}, false));
    }

    @Test
    void testMainPrintsSampleOutputs() {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream captured = new ByteArrayOutputStream();
        try {
            System.setOut(new PrintStream(captured));
            ScoreEvaluator.main(new String[] {});
        } finally {
            System.setOut(originalOut);
        }
        String output = captured.toString();
        assertTrue(output.contains("EXCELLENT"));
        assertTrue(output.contains("PASS"));
        assertTrue(output.contains("FAIL"));
    }
}
