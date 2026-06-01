package org.example;

import java.util.*;
import java.util.stream.Collectors;

public class ProgramInterview {

    public static void main(String[] args) {
        Map<String, Integer> map = new HashMap<>();
        map.put("Swapnil", 40);
        map.put("Dipanjay", 25);
        map.put("Jay", 19);
        map.put("Andrew", 44);

        System.out.println(map.entrySet().stream().min(Map.Entry.comparingByValue()));
        System.out.println(map.entrySet().stream().sorted(Map.Entry.<String, Integer>comparingByValue()
                .reversed()).map(Map.Entry::getKey).collect(Collectors.toList()));

        List<Emp> emps = new ArrayList<>();
        emps.add(new Emp("a", "fin", 76576.0d));
        emps.add(new Emp("b", "fin", 65668));
        emps.add(new Emp("c", "mgmt", 12344));
        emps.add(new Emp("d", "mgmt", 76541));
        emps.add(new Emp("e", "hr", 6565));
        emps.add(new Emp("f", "hr", 54566));
        emps.add(new Emp("g", "hr", 65434));

        System.out.println(emps.stream().sorted(Comparator.comparing(Emp::getSalary).reversed())
                .map(Emp::getName).collect(Collectors.joining(",")));

        System.out.println(emps.stream().mapToDouble(Emp::getSalary).sum());
        var res = emps.stream().collect(Collectors.groupingBy(Emp::getDept, Collectors.averagingDouble(Emp::getSalary)))
                .entrySet().stream().max(Map.Entry.comparingByValue());
        System.out.println("uyhfuyffyvuyfvu-  --"+res);

        bubbleSort(new int[]{5, 6, 7, 1, 2, 3});
        mergeTwoSortedArrays(new int[]{0, 7, 32, 0, 6, 0, 7, 1, 0}, new int[]{78, 8, 1, 5});

    }

    private static void mergeTwoSortedArrays(int[] arr1, int[] arr2) {
        System.out.println("-----------------ProgramInterview.mergeTwoSortedArrays");
        int index = 0;
        for (int i : arr1) {
            if (i != 0) {
                arr1[index++] = i;
            }
        }

        for (int i = index; i < arr1.length; i++) {
            arr1[index++] = 0;
        }
        System.out.println(Arrays.toString(arr1));

        System.out.println(Arrays.stream(arr1).boxed().sorted(Comparator.reverseOrder()).skip(1).limit(1).findFirst());

        for (int i = 0; i < arr1.length / 2; i++) {
            int tmp = arr1[i];
            arr1[i] = arr1[arr1.length - i - 1];
            arr1[arr1.length - i - 1] = tmp;
        }

        System.out.println(Arrays.toString(arr1));

        System.out.println("hehe".chars().mapToObj(c -> String.valueOf((char) c))
                .reduce("", (a, b) -> b + a));

        String s = "blablau";
        for (char c : s.toCharArray()) {
            if (s.indexOf(c) == s.lastIndexOf(c)) {
                System.out.println("First non repeated char is - " + c);
                break;
            }
        }

        String in = "geeksforgeeks";
        String longestSubString = null;
        int windowStart = 0, bestStart = 0, maxLength = 0;
        int k = 4;

        Map<Character, Integer> map = new LinkedHashMap<>();

        for (int windowEnd = 0; windowEnd < in.length(); windowEnd++) {
            char element = in.charAt(windowEnd);

            map.put(element, map.getOrDefault(element, 0) + 1);

            while (map.size() > k) {
                char toBeRemovedOrDecreased = in.charAt(windowStart);

                map.put(toBeRemovedOrDecreased, map.getOrDefault(toBeRemovedOrDecreased, 0) - 1);

                if (map.get(toBeRemovedOrDecreased) < 1) {
                    map.remove(toBeRemovedOrDecreased);
                }
                windowStart++;
            }

            if (windowEnd - windowStart + 1 > maxLength) {
                maxLength = windowEnd - windowStart + 1;
                bestStart = windowStart;
            }
        }

        System.out.println(in.substring(bestStart, maxLength));


    }




    private static void bubbleSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int tmp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = tmp;
                }
            }
        }

        System.out.println(Arrays.toString(arr));
    }


}
