package com.example;

import java.util.Arrays;

/**
 * Evaluates student scores using a loop and conditional branches.
 */
public class ScoreEvaluator {

    /**
     * Evaluates an array of integer scores and returns a classification grade.
     *
     * @param scores       array of integer scores (must not be null)
     * @param bonusEnabled whether a bonus of 20 points applies when at least one score >= 50
     * @return "EXCELLENT", "PASS", or "FAIL"
     */
    public String evaluateScores(int[] scores, boolean bonusEnabled) {
        if (scores == null) {
            throw new IllegalArgumentException("scores must not be null");
        }

        int total = 0;
        int passedCount = 0;

        for (int i = 0; i < scores.length; i++) {
            int score = scores[i];
            if (score >= 50) {
                total += score;
                passedCount++;
            } else {
                total += 10;
            }
        }

        if (bonusEnabled && passedCount > 0) {
            total += 20;
        }

        if (total >= 100) {
            return "EXCELLENT";
        } else if (total >= 50) {
            return "PASS";
        } else {
            return "FAIL";
        }
    }

    public static void main(String[] args) {
        ScoreEvaluator evaluator = new ScoreEvaluator();
        int[][] sampleInputs = {
            {80, 40},
            {50},
            {20, 30},
            {}
        };
        boolean[] bonusFlags = {true, false, true, false};

        for (int i = 0; i < sampleInputs.length; i++) {
            String result = evaluator.evaluateScores(sampleInputs[i], bonusFlags[i]);
            System.out.printf(
                "Input %s (bonus=%s) -> %s%n",
                Arrays.toString(sampleInputs[i]),
                bonusFlags[i],
                result
            );
        }
    }
}
