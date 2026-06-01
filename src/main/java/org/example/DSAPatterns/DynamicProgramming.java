package org.example.DSAPatterns;

public class DynamicProgramming {

    public static void main(String[] args) {
        partitionTwoSubsetsWithEqualSums(new int[]{1, 3, 7, 3});
    }

    public static void partitionTwoSubsetsWithEqualSums(int[] arr) {

        System.out.println("-------->>> partitionTwoSubsetsWithEqualSums");
        /*It's known as Knapsack Problem. Two equals to remember.
        Note: 1.If sum is odd then can't be partitioned.
              2.If one part equals to sum other part automatically equals.
              3.Maintain a boolean array to track.
              4.Iterate from right to left and deduct the element from dp[] index.
              input = [1,3,7,3] output = true :::: cause = [1,3,3] [7]--- total = 14*/

        if (arr.length == 1) {
            System.out.println(false);
            return;
        }

        int sum = 0;
        for (int j : arr) {
            sum += j;
        }

        if (sum % 2 != 0) { // If the sum is odd, it cannot be split into two equal integer subsets
            System.out.println(false);
            return;
        }

        int target = sum / 2;
        boolean[] dp = new boolean[target + 1];

        dp[0] = true;       // Base case: a sum of 0 is always possible (empty subset)

        // Traverse backwards to avoid using the same element multiple times
        // for the same subset (standard 0/1 Knapsack space optimization)
        for (int num : arr) {
            for (int i = target; i >= num; i--) {
                if (dp[i - num]) {
                    dp[target] = true;
                }
            }
        }

        System.out.println(dp[target]);
    }
}
