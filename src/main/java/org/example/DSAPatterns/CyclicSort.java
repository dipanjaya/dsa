package org.example.DSAPatterns;

import java.util.*;

public class CyclicSort {
    public static void main(String[] args) {
        int[] arr = {3, 1, 5, 4, 2};
        cyclicSort(arr);

        int[] missingArray = {2, 1, 0, 4};
        findMissingNum(missingArray);

        findAllMissingNumbers(new int[]{2, 3, 1, 8, 2, 3, 5, 1});
        findDuplicateNum(new int[]{1, 4, 4, 3, 2});
        findSmallestMissingPositiveNumber(new int[]{-3,1,5,4,2});
        findKthMissingElement(new int[]{3,-1,4,5,5}, 3);
    }

    private static void findKthMissingElement(int[] arr, int k) {
        System.out.println("--------------->>>>findKthMissingElement<<<<----------------");

        /*Phase -1 -> cyclic sort and swap only values inside the arr length*/
        for (int i = 0; i < arr.length; i++) {
            int correctIndex = arr[i]-1;
            if (arr[i] > 0 && arr[i]!=arr[correctIndex] && arr[i] <= arr.length){
                TwoPointersProgramsPattern.swap(arr, i, correctIndex);
            }else {
                i++;
            }
        }

        /*Phase -2 -> Store missing number which are inside the array length and expected max Kth*/
        List<Integer> result = new ArrayList<>();
        Set<Integer> extraNums = new HashSet<>();

        /*in = [3,-1,4,5,5], out = */
        for (int i = 0; i < arr.length && result.size() < k; i++) {
            if (arr[i] != i+1){
                result.add(i+1);
                extraNums.add(arr[i]);
            }
        }

        /*Phase 3 - increment and keep adding the value to list if it is not present in set*/
        int newNum = arr.length + 1;

        while (result.size() < k){
            if (!extraNums.contains(newNum)){
                result.add(newNum);
            }
            newNum++;
        }
            System.out.println(result);
    }

    private static void findSmallestMissingPositiveNumber(int[] arr) {
        System.out.println("\n------------------->>>>findSmallestMissingPositiveNumber");
        int i = 0;
        while (i < arr.length){
            int correctIndex = arr[i] - 1;
            if (arr[i] > 0 && arr[i] != arr[correctIndex] && arr[i] <= arr.length){
                TwoPointersProgramsPattern.swap(arr, i, correctIndex);
            }else {
                i++;
            }
        }

        System.out.println(Arrays.toString(arr));
        i = 0;

        while (i < arr.length){
            if (arr[i] != i+1){
                System.out.println("Smallest missing positive num : "+ (i+1));
                break;
            }else{
                i++;
            }
        }

    }

    private static void findDuplicateNum(int[] arr) {
        System.out.println("==================>>>>>findDuplicateNum");

        int i = 0;
        while (i < arr.length) {
            int correctIndex = arr[i] - 1;

            //Phase 1-  Number already at correct place
            if (arr[i] == i + 1) {
                i++;
            } else if (arr[i] == arr[correctIndex]) { //Duplicate found
                System.out.println("Found duplicate num : " + arr[i]);
                return;
            } else {
                TwoPointersProgramsPattern.swap(arr, i, correctIndex);
            }
        }
        System.out.println(Arrays.toString(arr));
    }

    private static void findAllMissingNumbers(int[] arr) {
        System.out.println("=================>>>>findAllMissingNumbers");

        /*Sample input = [2,3,1,8,2,3,5,1] and output = [4, 6, 7]*/
        int i = 0;
        /*Phase 1 -> hence array starts from 1 to n, correct index of num is arr[i] - 1 */
        while (i < arr.length) {
            int correctIndex = arr[i] - 1;
            if (arr[i] != arr[correctIndex]) {
                int tmp = arr[i];
                arr[i] = arr[correctIndex];
                arr[correctIndex] = tmp;
            } else {
                i++;
            }
        }

        /*Phase - 2 -> Traverse the array and print if current value doesn't match with index value*/
        for (int j = 0; j < arr.length; j++) {
            if (arr[j] != j + 1) {
                System.out.print((j + 1) + " ");
            }
        }
        System.out.println("\n" + Arrays.toString(arr));

    }

    private static void findMissingNum(int[] arr) {
        System.out.println("------->CyclicSort.findMissingNum");
        /*if the array element starts from 0 then to find index just use the value --> arr[i]*/

        /*TODO- ALGORITHM ->
           1. sort and swap it first, and don't consider value beyond the array length arr[i] < arr.length
           2. Traverse and check if array element not matching with the index if no print and break loop*/

        int i = 0;
        while (i < arr.length) {
            int correctIndex = arr[i];
            if (arr[i] < arr.length && arr[i] != arr[correctIndex]) {
                int tmp = arr[i];
                arr[i] = arr[correctIndex];
                arr[correctIndex] = tmp;
            } else {
                i++;
            }
        }

        for (int j = 0; j < arr.length; j++) {
            if (arr[j] != j) {
                System.out.println("Missing num is :: " + j);
                break;
            }
        }

//        System.out.println(Arrays.toString(arr));
    }

    private static void cyclicSort(int[] arr) {
        System.out.println("------->CyclicSort.cyclicSort");
        /* TODO- Core idea - check the number (num-1) is at correct index if not swap
         * 1. if the array 1st value starts from 1 then index will be -> arr[i] - 1
         * 2. if starts with 0 then index will be -> arr[i]*/
        int i = 0;
        while (i < arr.length) {
            int currentElementIndex = arr[i] - 1;
            if (arr[i] != arr[currentElementIndex]) {
                int tmp = arr[i];
                arr[i] = arr[currentElementIndex];
                arr[currentElementIndex] = tmp;
            } else {
                i++;
            }
        }
        System.out.println(Arrays.toString(arr) + "\n");
    }

}
