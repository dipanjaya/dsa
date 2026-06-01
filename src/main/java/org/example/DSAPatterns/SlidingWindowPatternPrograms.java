package org.example.DSAPatterns;

import java.util.*;
import java.util.stream.Collectors;

public class SlidingWindowPatternPrograms {

    public static void main(String[] args) {
        System.out.println(findLongestSubstringWithGivenDistinctChars("geeksforgeeks", 4));

        System.out.println(findLongestSubArrayOfOnes(new int[]{0, 1, 1, 0, 0, 0, 1, 1, 0, 1, 1}, 2));
        maximumSumSubarrayOfSizeK(new int[]{0, 7, 6, 3, 2, 1, 4}, 3);
        System.out.println(smallestSubarrayWithAGivenSum(new int[]{0, 7, 6, 3, 2, 1, 4}, 3));
        int[] arr = {1, 2, 3, -2, 5};
        int target = 5;
        contiguousSubArraySumEqualsToTarget(arr, target);
        fixedSizeSlidingSum(new int[]{1,2,3,4,5}, 3);
        findLongestContiguousSubArraysOfOnesAndZeros(new int[]{0,1,0});
        bestTimeToBuyAndSellAStock(new int[]{7,1,2,3,5,6});
    }

    private static void bestTimeToBuyAndSellAStock(int[] arr) {
        System.out.println("------------->>>>bestTimeToBuyAndSellAStock<<<<------------");

        int minPrice = Integer.MAX_VALUE, maxProfit = 0;

        for (int price : arr) {
            if (price < minPrice){
                minPrice = price;// update min price
            }

            int profit = price - minPrice;
            if (profit > maxProfit){
                maxProfit = profit;
            }
        }

        System.out.println("MinPrice : "+minPrice + "\n max profit : "+ maxProfit);

    }

    private static void findLongestContiguousSubArraysOfOnesAndZeros(int[] arr) {
        System.out.println("---------->>>>findLongestContiguousSubArraysOfOnesAndZeros");
        int sum = 0, maxLength = 0;
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);

        //Phase -1 -> change 0 to -1 so that adding equal of 1s and 0s will result always 0
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 0){
                arr[i] = -1;
            }
        }

        //Phase 2 -> prepare sum and store with indices in map
        /** Remember - If same sum already exists, subarray between them has equal 0 and 1**/
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];

            if (map.containsKey(sum)){
                int lastIndex = map.get(sum);
                maxLength = Math.max(lastIndex, i - lastIndex);
            }else {
                map.put(sum, i); //phase -3 -> else store the indices and sum
            }
        }

        System.out.println(maxLength);
    }

    private static void fixedSizeSlidingSum(int[] ints, int k) {
        System.out.println("--------->>>>fixedSizeSlidingSum<<<<-------------");
        /*input - [1,2,3,4,5], output - [1, 3, 6, 9, 11]---> Keep the array incrementing by adding last k values,
         if not available add remaining if less than given k. Sliding with greedy algorithm*/
        int windowSum = 0;
        for (int i = 0; i < ints.length; i++) {
            windowSum += ints[i];

            if (i >= k){
                windowSum -= ints[i - k];
            }

            ints[i] = windowSum;
        }

        System.out.println(Arrays.toString(ints));
    }

    public static void contiguousSubArraySumEqualsToTarget(int[] arr, int target) {
        System.out.println("\n--------------------Main.printSubarrays");
        Map<Integer, List<Integer>> map = new HashMap<>();
        map.put(0, new ArrayList<>(Arrays.asList(-1)));

        int windowSum = 0;

        for (int i = 0; i < arr.length; i++) {

            windowSum += arr[i];

            if (map.containsKey(windowSum - target)) {
                for (int startIndex : map.get(windowSum - target)) {
                    printArray(arr, startIndex + 1, i);
                }
            }

            map.computeIfAbsent(windowSum, k -> new ArrayList<>()).add(i);
        }
    }

    private static void printArray(int[] arr, int start, int end) {
        for (int i = start; i <= end; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    private static int smallestSubarrayWithAGivenSum(int[] arr, int target) {
        System.out.println("\n-----------------Main.smallestSubarrayWithAGivenSum");
        int windowStart = 0;
        int windowSum = 0;
        int minLength = Integer.MAX_VALUE;

        for (int windowEnd = 0; windowEnd < arr.length; windowEnd++) {
            windowSum += arr[windowEnd];

            while (windowSum >= target) {
                minLength = Math.min(minLength, windowEnd - windowStart + 1);
                windowSum -= arr[windowStart];
                windowStart++;
            }
        }

        return minLength == Integer.MAX_VALUE ? 0 : minLength;
    }

    private static void maximumSumSubarrayOfSizeK(int[] arr, int k) {
/*        Map<Integer, List<Integer>> map = new HashMap<>();
        List<Integer> nums;
        int sums = 0;

        for (int i = 0; i <= arr.length - k; i++) {
            nums = new ArrayList<>();
            for (int j = i; j < i + k; j++) {
                sums += arr[j];
                nums.add(arr[j]);
            }
            map.put(sums, nums);
            sums = 0;
        }

        System.out.println(map);
        System.out.println(map.entrySet().stream().max(Map.Entry.comparingByKey()));*/

        System.out.println("------------maximumSumSubarrayOfSizeK---------------");
        Map<Integer, List<Integer>> map = new LinkedHashMap<>();
        List<Integer> ints;
        int windowSum = 0;

        for (int i = 0; i < arr.length - k; i++) {
            ints = new LinkedList<>();
            for (int j = i; j < i + k; j++) {
                windowSum += arr[j];
                ints.add(arr[j]);
            }

            map.put(windowSum, ints);
            windowSum = 0;
        }

        System.out.println(map.entrySet().stream().sorted(Map.Entry.comparingByKey(Comparator.reverseOrder()))
                .limit(1).collect(Collectors.toList()));
        System.out.println(map.entrySet().stream().max(Map.Entry.comparingByKey()));

    }

    private static int findLongestSubArrayOfOnes(int[] arr, int k) {
        System.out.println("------------------Main.findLongestSubArrayOfOnes-----------------");

        /*Longest Subarray with ones after replacement: Given an array of 0s and 1s and a number ‘K’,
        find the length of the longest contiguous subarray of 1s after replacing at most ‘K’ 0s.*/

        /** --- Similar - Longest Substring with same letters after replacement: Given a string and a number ‘K’,
         find the length of the longest substring having all same letters after replacing at most ‘K’ letters.
         But here we use a Map and do inside for loop below --->

         public int findLength(String str, int k) {
         int windowStart = 0, maxLength = 0, maxRepeatLetterCount = 0;
         Map<Character, Integer> letterFrequencyMap = new HashMap<>();

         for (int windowEnd = 0; windowEnd < str.length(); windowEnd++) {
         char rightChar = str.charAt(windowEnd);
         letterFrequencyMap.put(rightChar, letterFrequencyMap.getOrDefault(rightChar, 0) + 1);

         // Update the count of the most frequent letter in the current window
         maxRepeatLetterCount = Math.max(maxRepeatLetterCount, letterFrequencyMap.get(rightChar));

         // Current window size is (windowEnd - windowStart + 1)
         // If remaining letters (total - maxRepeat) > k, we must shrink
         if (windowEnd - windowStart + 1 - maxRepeatLetterCount > k) {
         char leftChar = str.charAt(windowStart);
         letterFrequencyMap.put(leftChar, letterFrequencyMap.get(leftChar) - 1);
         windowStart++;
         }

         maxLength = Math.max(maxLength, windowEnd - windowStart + 1);
         }

         return maxLength;
         }*/

        int windowStart = 0, maxLength = 0, onesCount = 0;

        for (int windowsEnd = 0; windowsEnd < arr.length; windowsEnd++) {
            if (arr[windowsEnd] == 1) {
                onesCount++;
            }

            if ((windowsEnd - windowStart + 1) - onesCount > k) {
                if (arr[windowStart] == 1) {
                    onesCount--;
                }
                windowStart++;
            }
            maxLength = Math.max(maxLength, windowsEnd - windowStart + 1);
        }
        return maxLength;
    }

    public static String findLongestSubstringWithGivenDistinctChars(String in, int k) {
        System.out.println("----------------findLongestSubstringWithGivenDistinctChars---------------");
        /*Longest Substring with K Distinct Characters: Find the length of the longest substring
        with no more than ‘K’ distinct characters.*/

        /*Fruits into Baskets: Given an array of characters where each character represents a fruit tree, find the maximum number of fruits you can put in two baskets.*/

        int maxLength = 0, bestStart = 0, windowStart = 0;
        Map<Character, Integer> map = new HashMap<>();

        for (int windowEnd = 0; windowEnd < in.length(); windowEnd++) {
            char element = in.charAt(windowEnd);

            map.put(element, map.getOrDefault(element, 0) + 1);

            while (map.size() > k) {
                char toBeRemovedOrDecreased = in.charAt(windowStart);
                map.put(toBeRemovedOrDecreased, map.getOrDefault(toBeRemovedOrDecreased, 0) - 1);

                if (map.get(toBeRemovedOrDecreased) == 0) {
                    map.remove(toBeRemovedOrDecreased);
                }
                windowStart++;
            }

            if (windowEnd - windowStart + 1 > maxLength) {
                maxLength = windowEnd - windowStart + 1;
                bestStart = windowStart;
            }
        }
           /* when fruits program use below code to find max
            * //Update the maximum number of fruits collected so far
            maxFruits = Math.max(maxFruits, right - left + 1);*/

    return in.substring(bestStart, bestStart + maxLength);
    }

}

/*//    Fruits into Baskets: Given an array of characters where each character represents a fruit tree, find the maximum number of fruits you can put in two baskets.
        // Map to keep track of the fruit type and its count in the current window
        Map<Integer, Integer> basket = new HashMap<>();
        int left = 0;
        int maxFruits = 0;

        // The 'right' pointer expands the window
        for (int right = 0; right < fruits.length; right++) {
            int currentFruit = fruits[right];
            basket.put(currentFruit, basket.getOrDefault(currentFruit, 0) + 1);

            // If we have more than 2 types of fruits, shrink the window from the left
            while (basket.size() > 2) {
                int fruitToRemove = fruits[left];
                basket.put(fruitToRemove, basket.get(fruitToRemove) - 1);

                // If count drops to 0, remove that fruit type from the basket
                if (basket.get(fruitToRemove) == 0) {
                    basket.remove(fruitToRemove);
                }
                left++; // Shrink the window
            }

            // Update the maximum number of fruits collected so far
            maxFruits = Math.max(maxFruits, right - left + 1);
        }

        return maxFruits;
    }*/
//        int[] example = {1, 2, 3, 2, 2};
//        System.out.println("Maximum fruits: " + totalFruit(example)); // Output: 4