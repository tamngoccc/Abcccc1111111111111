package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.Test;

/**
 * Path coverage tests for {@link ScoreEvaluator} (Issue #2).
 *
 * <p>Covers all feasible execution paths in {@link ScoreEvaluator#evaluateScores(int[], boolean)}:
 * null guard, 0/1/2 loop iterations with all branch sequences inside the loop (T/F),
 * bonusEnabled && passedCount > 0 (true, false via bonusEnabled=false, false via passedCount=0),
 * and all feasible grade outcomes ("FAIL", "PASS", "EXCELLENT"), plus main().
 */
class ScoreEvaluatorPathCoverageTest {

    private final ScoreEvaluator evaluator = new ScoreEvaluator();

    // P01: scores == null -> throws IllegalArgumentException
    @Test
    void path01_nullScores_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> evaluator.evaluateScores(null, false));
    }

    // P02: 0 iterations, bonusEnabled=false -> FAIL
    @Test
    void path02_zeroIterations_bonusFalse_fail() {
        assertEquals("FAIL", evaluator.evaluateScores(new int[] {}, false));
    }

    // P03: 0 iterations, bonusEnabled=true (passedCount == 0, bonus skipped) -> FAIL
    @Test
    void path03_zeroIterations_bonusTrue_fail() {
        assertEquals("FAIL", evaluator.evaluateScores(new int[] {}, true));
    }

    // P04: 1 iteration [F], bonusEnabled=false -> FAIL
    @Test
    void path04_oneIterationFalse_bonusFalse_fail() {
        assertEquals("FAIL", evaluator.evaluateScores(new int[] {20}, false));
    }

    // P05: 1 iteration [F], bonusEnabled=true (passedCount == 0) -> FAIL
    @Test
    void path05_oneIterationFalse_bonusTrue_fail() {
        assertEquals("FAIL", evaluator.evaluateScores(new int[] {20}, true));
    }

    // P06: 1 iteration [T], bonusEnabled=false -> PASS
    @Test
    void path06_oneIterationTrue_bonusFalse_pass() {
        assertEquals("PASS", evaluator.evaluateScores(new int[] {50}, false));
    }

    // P07: 1 iteration [T], bonusEnabled=false -> EXCELLENT
    @Test
    void path07_oneIterationTrue_bonusFalse_excellent() {
        assertEquals("EXCELLENT", evaluator.evaluateScores(new int[] {100}, false));
    }

    // P08: 1 iteration [T], bonusEnabled=true -> PASS
    @Test
    void path08_oneIterationTrue_bonusTrue_pass() {
        assertEquals("PASS", evaluator.evaluateScores(new int[] {50}, true));
    }

    // P09: 1 iteration [T], bonusEnabled=true -> EXCELLENT
    @Test
    void path09_oneIterationTrue_bonusTrue_excellent() {
        assertEquals("EXCELLENT", evaluator.evaluateScores(new int[] {80}, true));
    }

    // P10: 2 iterations [F -> F], bonusEnabled=false -> FAIL
    @Test
    void path10_twoIterationsFF_bonusFalse_fail() {
        assertEquals("FAIL", evaluator.evaluateScores(new int[] {10, 20}, false));
    }

    // P11: 2 iterations [F -> F], bonusEnabled=true (passedCount == 0) -> FAIL
    @Test
    void path11_twoIterationsFF_bonusTrue_fail() {
        assertEquals("FAIL", evaluator.evaluateScores(new int[] {10, 20}, true));
    }

    // P12: 2 iterations [T -> F], bonusEnabled=false -> PASS
    @Test
    void path12_twoIterationsTF_bonusFalse_pass() {
        assertEquals("PASS", evaluator.evaluateScores(new int[] {50, 20}, false));
    }

    // P13: 2 iterations [T -> F], bonusEnabled=false -> EXCELLENT
    @Test
    void path13_twoIterationsTF_bonusFalse_excellent() {
        assertEquals("EXCELLENT", evaluator.evaluateScores(new int[] {90, 20}, false));
    }

    // P14: 2 iterations [T -> F], bonusEnabled=true -> PASS
    @Test
    void path14_twoIterationsTF_bonusTrue_pass() {
        assertEquals("PASS", evaluator.evaluateScores(new int[] {50, 20}, true));
    }

    // P15: 2 iterations [T -> F], bonusEnabled=true -> EXCELLENT
    @Test
    void path15_twoIterationsTF_bonusTrue_excellent() {
        assertEquals("EXCELLENT", evaluator.evaluateScores(new int[] {80, 20}, true));
    }

    // P16: 2 iterations [F -> T], bonusEnabled=false -> PASS
    @Test
    void path16_twoIterationsFT_bonusFalse_pass() {
        assertEquals("PASS", evaluator.evaluateScores(new int[] {20, 50}, false));
    }

    // P17: 2 iterations [F -> T], bonusEnabled=false -> EXCELLENT
    @Test
    void path17_twoIterationsFT_bonusFalse_excellent() {
        assertEquals("EXCELLENT", evaluator.evaluateScores(new int[] {20, 90}, false));
    }

    // P18: 2 iterations [F -> T], bonusEnabled=true -> PASS
    @Test
    void path18_twoIterationsFT_bonusTrue_pass() {
        assertEquals("PASS", evaluator.evaluateScores(new int[] {20, 50}, true));
    }

    // P19: 2 iterations [F -> T], bonusEnabled=true -> EXCELLENT
    @Test
    void path19_twoIterationsFT_bonusTrue_excellent() {
        assertEquals("EXCELLENT", evaluator.evaluateScores(new int[] {20, 80}, true));
    }

    // P20: 2 iterations [T -> T], bonusEnabled=false -> EXCELLENT
    // (PASS and FAIL are infeasible when two scores are >= 50 since total >= 100)
    @Test
    void path20_twoIterationsTT_bonusFalse_excellent() {
        assertEquals("EXCELLENT", evaluator.evaluateScores(new int[] {50, 50}, false));
    }

    // P21: 2 iterations [T -> T], bonusEnabled=true -> EXCELLENT
    @Test
    void path21_twoIterationsTT_bonusTrue_excellent() {
        assertEquals("EXCELLENT", evaluator.evaluateScores(new int[] {50, 50}, true));
    }

    // P22: main() execution path
    @Test
    void path22_mainExecutionPath() {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream captured = new ByteArrayOutputStream();
        try {
            System.setOut(new PrintStream(captured));
            ScoreEvaluator.main(new String[] {});
        } finally {
            System.setOut(originalOut);
        }
        String output = captured.toString();
        assertTrue(output.contains("Input [80, 40] (bonus=true) -> EXCELLENT"));
        assertTrue(output.contains("Input [] (bonus=false) -> FAIL"));
    }
}
