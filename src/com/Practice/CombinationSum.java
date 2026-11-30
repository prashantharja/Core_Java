package com.Practice;
import java.util.*;

public class CombinationSum {

    public static List<List<Integer>> findCombinations(int[] arr, int target) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(arr); // sort for early termination
        backtrack(arr, target, 0, new ArrayList<>(), result);
        return result;
    }

    private static void backtrack(int[] arr, int remaining, int start,
                                   List<Integer> current, List<List<Integer>> result) {
        if (remaining == 0) {
            result.add(new ArrayList<>(current)); // found valid combination
            return;
        }

        for (int i = start; i < arr.length; i++) {
            if (arr[i] > remaining) break; // prune: no point continuing

            // Skip duplicates (if array has duplicate values)
            if (i > start && arr[i] == arr[i - 1]) continue;

            current.add(arr[i]);
            backtrack(arr, remaining - arr[i], i + 1, current, result);
            current.remove(current.size() - 1); // backtrack
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 12, 14};
        int target = 15;

        List<List<Integer>> combinations = findCombinations(arr, target);

        System.out.println("Combinations that sum to " + target + ":");
        for (List<Integer> combo : combinations) {
            System.out.println(combo);
        }
        System.out.println("Total combinations: " + combinations.size());
    }
}