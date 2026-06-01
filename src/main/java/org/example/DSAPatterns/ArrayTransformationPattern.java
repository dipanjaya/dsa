package org.example.DSAPatterns;

import java.util.Arrays;

public class ArrayTransformationPattern {

    public static void main(String[] args) {
        increaseArrayTransformationUsingContiguousSegment();
        convertNumericalToRoman(5478);
    }

    private static void convertNumericalToRoman(int num) {
        System.out.println("----------->>>>convertNumericalToRoman<<<<--------------");
    }

    private static void increaseArrayTransformationUsingContiguousSegment() {
/*
        Minimum number of operations to make an array increasing
        (or variants like increasing array transformation using contiguous segments).
*/

        int[] arr = {7,1,1};
        int operations = 0;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i]<=arr[i-1]){
                int required = arr[i-1] + 1 -arr[i];
                arr[i] += required;
                operations+=required;
            }
        }
        System.out.println(operations);
        System.out.println(Arrays.toString(arr));

    }
}
