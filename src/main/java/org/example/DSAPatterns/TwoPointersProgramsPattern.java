package org.example.DSAPatterns;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class TwoPointersProgramsPattern {

    public static void main(String[] args) {
        pairWithTargetSum(new int[]{1, 2, 3, 4, 5, 6}, 9);
        removeDuplicatesInPlace(new int[]{1, 2, 2, 3, 4, 5, 5, 6});
        squaringASortedArray(new int[]{1, 3,3, 5, 6, 8});
        tripletSumToZero(new int[]{1, -2, -1, 1, 0, 1, 3, 0, 1, 2, -1, -3});
        compareStringContainingBackspaces("t#abc##", "b#a");
        tripletSumCloseToTarget(new int[]{1, 3, 1, 2, 0, 1}, 7);
        subarraysWithProductsLessThanTarget(new int[]{2, 5, 3, 10}, 30);
        quadrupletsEqualsToSum(new int[]{-2,-1,1,1,2,2},0);
        dutchNationalFlag(new int[]{2,0,2,1,0,1});
        containerWithMostWater(new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7});
    }

    private static void containerWithMostWater(int[] arr) {
        System.out.println("\n------------>>>>containerWithMostWater<<<<-----------");
        int maxArea = 0;
        int left = 0, right = arr.length - 1;

        while (left < right){
            int height = Math.min(arr[left], arr[right]);

            int width = right - left;

            int area = height * width;

            maxArea = Math.max(maxArea, area);

            if (arr[left] < arr[right]){
                left++;
            }else {
                right--;
            }
        }

        System.out.println(maxArea);
    }

    private static void dutchNationalFlag(int[] arr) {
        System.out.println("------------>>>>.dutchNationalFlag<<<<-----------");
        
        /*three pointer partitioning - [2,0,1,2,1,0] -> [0, 0, 1, 1, 2, 2]*/
        
        int left = 0, mid = 0, right = arr.length -1;
        while (mid <= right){
            if (arr[mid] == 0){
                swap(arr, left, mid);
                mid++;
                left++;
            } else if (arr[mid] == 1) {
                mid++;
            } else if (arr[mid] == 2) {
                swap(arr, mid, right);
                right--;
            }
        }
        System.out.println(Arrays.toString(arr));
    }

    public static void swap(int[] arr, int left, int right){
        int tmp = arr[left];
        arr[left] = arr[right];
        arr[right] = tmp;
    }

    private static void quadrupletsEqualsToSum(int[] arr, int target) {
        System.out.println("\n\n---------TwoPointersProgramsPattern.quadrupletsEqualsToSum");
        /*Four sum*/

        Arrays.sort(arr);
        for (int i = 0; i < arr.length - 3; i++) {
            if (arr[i] == arr[i+1] && i > 0)continue;

            for (int j = i+1; j < arr.length - 2; j++) {
                int left = j + 1, right = arr.length-1;

                while (left < right){
                    int sum = arr[i]+arr[j]+arr[left]+arr[right];

                    if (sum==target){
                        System.out.println(List.of(arr[i],arr[j],arr[left],arr[right]).toString());
                        left++;
                        right--;
                        if (arr[left]==arr[left-1] )left++;
                        if (arr[right]==arr[right+1] && right<arr.length-1)right--;
                    } else if (sum<target) {
                        left++;
                    }else {
                        right--;
                    }
                }
            }
        }


    }

    private static void subarraysWithProductsLessThanTarget(int[] arr, int target)  {
        /** Subarrays with Product Less than a Target: Find all contiguous subarrays whose product is less than a target number.*/

        System.out.println("\nTwoPointersProgramsPattern.subarraysWithProductsLessThanTarget");
        List<List<Integer>> productsList = new ArrayList<>();
        List<Integer> elements;
        int windowStart = 0, product = 1;

        for (int windowEnd = 0; windowEnd < arr.length; windowEnd++) {
            elements = new LinkedList<>();
            product *= arr[windowEnd];

            while (product >= target && windowStart <= windowEnd) {
                int toBeRemoved = arr[windowStart];
                product /= toBeRemoved;
                windowStart++;
            }
            for (int i = windowEnd; i >= windowStart; i--) {
                elements.add(0,arr[i]);
                productsList.add(new ArrayList<>(elements));

            }

        }

        System.out.println(productsList);
    }

    private static void tripletSumCloseToTarget(int[] arr, int target) {
        System.out.println("TwoPointersProgramsPattern.tripletSumCloseToTarget");
        /**Triplet Sum Close to Target: Find a triplet in an array whose sum is as close to the target number as possible.*/

        Arrays.sort(arr);
        int closestSum = Integer.MAX_VALUE;
        for (int i = 0; i < arr.length - 2; i++) {
            int left = i + 1, right = arr.length - 1;

            int currentSum = arr[i] + arr[left] + arr[right];

            while (left < right) {
                if (Math.abs(target - currentSum) < Math.abs(target - closestSum)) {
                    closestSum = currentSum;
                } else if (closestSum < target) {
                    left++;
                } else {
                    right--;
                }
            }
        }

        System.out.println(closestSum);
    }

    private static void compareStringContainingBackspaces(String a, String b) {
        System.out.println("TwoPointersProgramsPattern.compareStringContainingBackspaces");

        /**Comparing Strings containing Backspaces: Given two strings containing backspaces (represented by ‘#’),
         * check if the two strings are equal.*/

        String resA = processSkipMechanism(a);
        String resB = processSkipMechanism(b);

        System.out.println(a + " :: " + b + "--- result - " + resA.equals(resB));
        /*Input String 1 (s)	Input String 2 (t)	Final Form (s)	Final Form (t)	Output
                "ab#c"	                "ad#c"	        "ac"	        "ac"	    True
                "ab##"	                "c#d#"	        ""	            ""	        True
                "a#c"	                "b"	            "c" 	        "b"	        False
                "a##c"	                "#a#c"	        "c"	            "c"	        True*/
    }

    private static String processSkipMechanism(String a) {

        int skipCounter = 0;
        StringBuilder aBuilder = new StringBuilder();

        for (int right = a.length() - 1; right >= 0; right--) {
            if (a.charAt(right) == '#') {
                skipCounter++;
            } else if (skipCounter > 0) {
                skipCounter--;
            } else {
                aBuilder.append(a.charAt(right));
            }
        }
        return aBuilder.toString();
    }


    private static void tripletSumToZero(int[] arr) {
        System.out.println("TwoPointersProgramsPattern.tripletSumToZero");
        /*Triplet Sum to Zero: Find all unique triplets in an array that sum to zero.*/

        Arrays.sort(arr);
        int left = 0, right = arr.length - 1;

        for (int i = 0; i < arr.length - 2; i++) {
            left = i + 1;

            //Skip duplicates
            if (left<right && arr[left] == arr[left-1])continue;

            while (left < right) {
                int sum = arr[i] + arr[left] + arr[right];
                if (sum == 0) {
                    System.out.println(arr[i] + " :: " + arr[left] + " :: " + arr[right]);
                    left++;
                    right--;

                    //Skip duplicates
                    if (arr[left]==arr[left-1])left++;
                    if (arr[right]==arr[right+1])right--;

                } else if (sum < 0) {
                    left++;
                } else {
                    right--;
                }
            }
        }
    }


    private static void squaringASortedArray(int[] arr) {
        System.out.println("TwoPointersProgramsPattern.squaringASortedArray");
        /*Squaring a Sorted Array: Given a sorted array, create a new array containing squares of all the numbers of the input array in sorted order.*/

        int left = 0, right = arr.length - 1, index = arr.length - 1;
        int[] res = new int[arr.length];

        while (left <= right) {
            int leftSqr = arr[left] * arr[left];
            int rightSqr = arr[right] * arr[right];

            if (leftSqr > rightSqr) {
                res[index] = leftSqr;
                left++;
            } else {
                res[index] = rightSqr;
                right--;
            }
            index--;
        }
    }

    private static void removeDuplicatesInPlace(int[] arr) {
        System.out.println("---------------->>>>removeDuplicatesInPlace");
        /*Remove Duplicates: Remove all duplicates from a sorted array in-place and return the new length.*/

        int left = 0;
        for (int right = 1; right < arr.length; right++) {
            if (arr[left]!=arr[right]){
                left++;
                arr[left] = arr[right];
            }
        }
        System.out.println(Arrays.toString(Arrays.stream(arr).limit(left+1).toArray()));
    }

    private static void pairWithTargetSum(int[] arr, int target) {
        System.out.println("TwoPointersProgramsPattern.pairWithTargetSum");

        /*Pair with Target Sum: Find a pair in a sorted array that adds up to a target number.*/

        int left = 0, right = arr.length - 1;

        while (left < right) {
            int currentSum = arr[left] + arr[right];
            if (currentSum == target) {
                System.out.println(arr[left] + " :: " + arr[right]);
                return;
            } else if (currentSum < target) {
                left++;
            } else {
                right--;
            }
        }

        System.out.println(-1 + " :: " + -1);
    }
}
