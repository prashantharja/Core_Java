package com.Practice;
import java.util.*;

public class CombinationSum2 {


    public static List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        // 1. Sort to enable early termination (pruning)
        Arrays.sort(candidates);
        backtrack(candidates, target, 0, new ArrayList<>(), result);
        return result;
    }

    private static void backtrack(int[] candidates, int remaining, int start,
                                  List<Integer> current, List<List<Integer>> result) {
        // Base case: Valid combination found
        if (remaining == 0) {
            result.add(new ArrayList<>(current)); // Take a snapshot
            return;
        }

        for (int i = start; i < candidates.length; i++) {
            // Pruning: Since array is sorted, if candidates[i] > remaining,
            // all subsequent elements will also be too large.
            if (candidates[i] > remaining) {
                break;
            }

            // 1. CHOOSE
            current.add(candidates[i]);

            // 2. EXPLORE
            // CRITICAL: We pass 'i' (NOT 'i + 1') to allow reusing the same element unlimited times
            backtrack(candidates, remaining - candidates[i], i, current, result);

            // 3. UN-CHOOSE (Backtrack)
            current.remove(current.size() - 1);
        }
    }

    public static void main(String[] args) {
        int[] candidates1 = {2, 3, 6, 7};
        int target1 = 7;
        System.out.println("Example 1: " + combinationSum(candidates1, target1));
        // Output: [[2, 2, 3], [7]]

        int[] candidates2 = {2, 3, 5};
        int target2 = 8;
        System.out.println("Example 2: " + combinationSum(candidates2, target2));
        // Output: [[2, 2, 2, 2], [2, 3, 3], [3, 5]]

        int[] candidates3 = {2};
        int target3 = 1;
        System.out.println("Example 3: " + combinationSum(candidates3, target3));
        // Output: []
    }
}