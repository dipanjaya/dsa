package org.example;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        palindrome(435534);
//        armstrong(153);
//        strong(145);
//        reverse(143);
//        countDigits(14332);
//        parenthesisPair("(],{),[}, (},{)");
//        palindromeString("igit");
//        findVowelsAndConsonants("international");
//        removeDuplicateChars("internationalism");
//        checkIfAnagram("geeks", "skeeg");
//        firstNonRepeatingCharacter("internationalism");
//        characterFrequency("skeeg");
//        reverseWordsInSentence("reverse words in a sentence");
//        longestWordInSentence("longest word in a sentence");
//        convertStringToInteger("21");

        /*array dsa*/
//        findMaxAndMinElement(new int[]{1, 7, 32, 64, 6, 5, 76, 55, 0});
//        reverseArray(new int[]{1, 7, 32, 6, 5, 76});
        secondLargestElement(new int[]{1, 7, 32, 6, 5, 76});
//        frequencyOfElements(new int[]{1, 7, 32, 64, 6, 5, 7, 1, 0});
        moveAllZerosToEnd(new int[]{0, 7, 32, 0, 6, 0, 7, 1, 0});
        //        rotateArrayRight(new int[]{1,2,3,4,5},3);
        //        rotateArrayLeft(new int[]{1,2,3,4,5},1);
        mergeTwoSortedArrays(new int[]{1, 2, 5, 10}, new int[]{1, 5, 8, 78});
        findMissingNum(new int[]{2, 5, 8});
        findAPairEqualsToTarget();
        System.out.println("END-----------------------Main.smallestSubarrayWithAGivenSum");

        int[] arr1 = new int[]{1, 1, 2, 3, 3, 4};
        int length = removeDuplicatesInPlace(arr1);
        for (int i = 0; i < length; i++) {
            System.out.print(arr1[i] + " ");
        }
        System.out.println();

        String s = "pq12s56";
        System.out.println("----Filter characters only----\n" +
                s.chars().filter(Character::isLetter).mapToObj(e -> String.valueOf((char) e)).collect(Collectors.joining()));

        squaringASortedArray(new int[]{2, 3, 4});
        stringCombinations("abc");

        findLongestSubstringWithLength("geeksforgeeks");

        String expression1 = "({})";
        System.out.println(areParenthesisBalanced(expression1));

        groupAnagrams(new ArrayList<>(Arrays.asList("eat", "tea", "tan", "ate", "nat", "bat")));

        storeInCorrectPosition(new int[]{2, 3, 5, 7}, 4);

        longestCommonPrefix(new String[]{"flower", "flow", "flight"});

        int x = 5,b = 10;
        x = (x+b) - (b=x);
        System.out.println(x+"::"+b);
    }

    private static void longestCommonPrefix(String[] arr) {
        System.out.println("----------->>>>longestCommonPrefix<<<<-------------");
        String current = arr[0], res = null;
        for (int i = 0; i < current.length(); i++) {
            char ch = current.charAt(i);

            for (int j = 1; j < arr.length; j++) {
                String str = arr[j];
                if (i >= str.length() || ch != str.charAt(i)) {
                    System.out.println(current.substring(0, i));
                    return;
                }
            }
        }
    }

    private static void storeInCorrectPosition(int[] arr, int k) {
        System.out.println("-------->>>>storeInCorrectPosition<<<<-----------");

        int[] res = new int[arr.length + 1];
        int left = 0, index = 0;

        while (left < arr.length && arr[left] < k) {
            res[index++] = arr[left++];
        }
        res[index++] = k;

        while (left < arr.length) {
            res[index++] = arr[left++];
        }

        System.out.println(Arrays.toString(res));
    }

    private static void groupAnagrams(List<String> list) {
        System.out.println("------------->>>groupAnagrams");

        Map<String, List<String>> map = new HashMap<>();
        for (String str : list) {
            char[] arr = str.toCharArray();
            Arrays.sort(arr);
            String sortedStr = new String(arr);
            map.putIfAbsent(sortedStr, new ArrayList<>());
            if (map.containsKey(sortedStr)) map.get(sortedStr).add(str);
        }
        System.out.println(map.values());
        /*Input: ["eat", "tea", "tan", "ate", "nat", "bat"]
            Output:

            [
              ["eat","tea","ate"],
              ["tan","nat"],
              ["bat"]
            ]*/

    }

    private static boolean areParenthesisBalanced(String in) {
        System.out.println("-------------->>> areParenthesisBalanced");
        Stack<Character> stack = new Stack<>();
        char[] arr = in.toCharArray();
        for (char c : arr) {
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
            } else if (c == ')' || c == '}' || c == ']') {
                if (stack.empty()) return false;
                char lastElement = stack.pop();
                if (lastElement == '(' && c == ')' || lastElement == '{' && c == '}'
                        || lastElement == '[' && c == ']') {
                    return true;
                }
            }
        }

        return stack.empty();
    }


    private static void findLongestSubstringWithLength(String str) {
        String longestSubString = null;
        int longestSubStringLength = 0;

        Map<Character, Integer> map = new LinkedHashMap<>();
        char[] arr = str.toCharArray();
        for (int i = 0; i < arr.length; i++) {
            if (!map.containsKey(arr[i])) {
                map.put(arr[i], i);
            } else {
                i = map.get(arr[i]);
                map.clear();
            }

            if (map.size() > longestSubStringLength) {
                longestSubString = map.keySet().toString();
                longestSubStringLength = map.size();
            }
        }

        System.out.println("findLongestSubstringWithLength - " + longestSubString);

//        System.out.println(str.chars().mapToObj(value -> (char) value)
//        .collect(Collectors.groupingBy(character -> character, Collectors.counting()))
//        .entrySet().stream().max(Map.Entry.comparingByKey()));
    }

    private static void stringCombinations(String in) {
        generateCombinations(in);
    }

    private static void generateCombinations(String str) {
        backtrack(str, 0, "");
    }

    private static void backtrack(String str, int index, String current) {
        if (!current.isEmpty()) {
            System.out.println(current);
        }

        for (int i = index; i < str.length(); i++) {
            backtrack(str, i + 1, current + str.charAt(i));
        }
    }

    private static void squaringASortedArray(int[] arr) {
        System.out.println("-----------------squaringASortedArray-----------------------");
        int left = 0, right = arr.length - 1, index = arr.length - 1;

        while (left <= right) {
            int leftSqr = arr[left] * arr[left];
            int rightSqr = arr[right] * arr[right];

            if (leftSqr > rightSqr) {
                arr[index] = leftSqr;
                left++;
            } else {
                arr[index] = rightSqr;
                right--;
            }
            index--;
        }

        System.out.println(Arrays.toString(arr));
    }

    private static int removeDuplicatesInPlace(int[] arr) {
        System.out.println("-----------removeDuplicatesInPlace--------------");
        int left = 0;
        for (int right = 1; right < arr.length; right++) {
            if (arr[left] != arr[right]) {
                left++;
                arr[left] = arr[right];
            }
        }

        System.out.println(Arrays.toString(arr));
        return left + 1;
    }


    private static void findAPairEqualsToTarget() {
        System.out.println("-----------------------------findAPairEqualsToTarget---------------");
        int[] arr = new int[]{0, -1, 2, -3, 1};
        int target = -2;

        Set<Integer> set = new HashSet<>();

        for (int i : arr) {
            int complement = target - i;

            if (set.contains(complement)) {
                System.out.println(i + " : " + complement);
                break;
            }
            set.add(complement);
        }

        System.out.println(false);


        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) {
                    System.out.println(arr[i] + " : " + arr[j]);
                    break;
                }
            }
        }

        /*Given an array arr[] of n integers and a target value, check if there exists a pair whose sum equals the target

        Input: arr[] = [0, -1, 2, -3, 1], target = -2

        Output: true

        Explanation: There is a pair (1, -3) with the sum equal to given target, 1 + (-3) = -2.

        Input: arr[] = [1, -2, 1, 0, 5], target = 0

        Output: false

        Explanation: There is no pair with sum equals to given target.*/
    }

    private static void findMissingNum(int[] arr) {
        System.out.println("----------->Main.findMissingNum");

        /**----------------------using cyclic sort pattern-----------------------------*/
        int[] in = {2, 1, 0, 4};
        int i = 0;
        while (i < in.length) {
            int correctIndex = in[i];
            if (in[i] < in.length && in[i] != in[correctIndex]) {
                int tmp = in[i];
                in[i] = in[correctIndex];
                in[correctIndex] = tmp;
            } else {
                i++;
            }
        }

        System.out.println(Arrays.toString(in) + "\n"+"------------using stream----------");

        /**-------------->using stream-------------*/
        int min = Arrays.stream(arr).min().getAsInt();
        int max = Arrays.stream(arr).max().getAsInt();

        Set<Integer> seen = Arrays.stream(arr).boxed().collect(Collectors.toSet());
        System.out.println(IntStream.rangeClosed(min, max)
                .filter(value -> !seen.contains(value)).boxed().collect(Collectors.toList()));
    }

    private static void mergeTwoSortedArrays(int[] arr1, int[] arr2) {

        System.out.println("\n\n----------------mergeTwoSortedArrays--------------");
        int i = 0, j = 0, k = 0;
        int[] merged = new int[arr1.length + arr2.length];

        while (i < arr1.length && j < arr2.length) {
            if (arr1[i] <= arr2[j]) {
                merged[k++] = arr1[i++];
            } else {
                merged[k++] = arr2[j++];
            }
        }
        while (i < arr1.length) {
            merged[k++] = arr1[i++];
        }
        while (j < arr2.length) {
            merged[k++] = arr2[j++];
        }

        System.out.println(Arrays.toString(merged));

    }

    private static void moveAllZerosToEnd(int[] arr) {
        int[] newArr = new int[arr.length];
        int counter = 0;
        for (int j : arr) {
            if (j != 0) {
                newArr[counter] = j;
                counter++;
            }
        }

//        for (int i = 0; i < arr.length; i++) {
//            arr[i] = newArr[i];
//        }
        System.out.println(Arrays.toString(newArr));

        System.out.println("------------without extra space-------------");
        int index = 0;
        for (int num : arr) {
            if (num != 0) {
                arr[index++] = num;
            }
        }
        while (index < arr.length) {
            arr[index++] = 0;
        }
        System.out.println(Arrays.toString(arr));
    }

    private static void frequencyOfElements(int[] arr) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int element : arr) {
            var r = map.containsKey(element) ? map.put(element, map.get(element) + 1) : map.put(element, 1);
        }

        System.out.println(map);

//        System.out.println(Arrays.stream(arr).boxed().collect(Collectors.groupingBy(Integer::intValue, Collectors.counting())));
    }

    private static void secondLargestElement(int[] arr) {
        System.out.println("---------------------secondLargestElement---------------------------");
        System.out.println(Arrays.stream(arr).boxed().sorted(Comparator.reverseOrder())
                .skip(1).limit(1).findFirst().get());
    }

    private static void reverseArray(int[] arr) {
        for (int i = 0; i < arr.length / 2; i++) {
            int tmp = arr[i];
            arr[i] = arr[(arr.length - 1) - i];
            arr[(arr.length - 1) - i] = tmp;
        }
        System.out.println("reverse---" + Arrays.toString(arr));
    }

    private static void findMaxAndMinElement(int[] ints) {
//        System.out.println("------------------------stream way");
//        Arrays.sort(ints);
//        System.out.println(Arrays.stream(ints).max().orElseGet(null));
//        System.out.println(Arrays.stream(ints).min().getAsInt());

        /*System.out.println("------------------------sorting way");
        for (int i = 0; i < ints.length; i++) {
            for (int j = i+1; j < ints.length; j++) {
                if (ints[i] > ints[j]){
                    int temp = ints[i];
                    ints[i]= ints[j];
                    ints[j] = temp;
                }
            }
        }
        System.out.println(ints[0]+" lowest ---::--- highest "+ ints[ints.length-1]);*/

        System.out.println("------------------------one pass");
        int max = ints[0];
        int min = ints[0];

        for (int i = 1; i < ints.length; i++) {
            if (ints[i] > max) {
                max = ints[i];

            }
            if (ints[i] < min) {
                min = ints[i];
            }
        }

        System.out.println("Max: " + max + "--- Min: " + min);

    }

    private static void convertStringToInteger(String number) {
        if (number.contains(" "))
            return;
        int res = 0;
        char[] arr = number.toCharArray();
        for (char c : arr) {
            if (Character.isDigit(c)) {
                int digit = c - '0';
                res = res * 10 + digit;
            } else {
                return;
            }
        }

        System.out.println(res);
    }

    private static void longestWordInSentence(String in) {
        String[] arr = in.split(" ");
        System.out.println(Arrays.stream(arr).collect(Collectors.toMap(s -> s, String::length, (existing, replacement) -> existing, LinkedHashMap::new)).
                entrySet().stream().max(Map.Entry.comparingByValue()));
    }

    private static void reverseWordsInSentence(String in) {
        String[] arr = in.split(" ");
        System.out.println(Arrays.stream(arr).map(str -> str.chars()
                .mapToObj(ch -> String.valueOf((char) ch)).reduce("", (a, b) -> b + a)).collect(Collectors.joining(" ")));
        /*StringJoiner joiner = new StringJoiner(" ");
        for (String s : arr) {
            String out = IntStream.iterate(s.length() - 1, j -> j >= 0, j -> j - 1)
                    .mapToObj(value -> String.valueOf((char) s.charAt(value))).collect(Collectors.joining());
            joiner.add(out);
        }

        System.out.println(joiner);*/
    }

    private static void characterFrequency(String in) {
        System.out.println(in.chars().mapToObj(s -> String.valueOf((char) s))
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting())));
    }

    private static void firstNonRepeatingCharacter(String in) {
        for (char c : in.toCharArray()) {
            if (in.indexOf(c) == in.lastIndexOf(c)) {
                System.out.println("firstNonRepeatingCharacter - " + c);
                break;
            }
        }

        in.chars().mapToObj(s -> String.valueOf((char) s)).filter(c -> in.indexOf(c) == in.lastIndexOf(c)).findFirst();
    }

    private static void checkIfAnagram(String first, String second) {
        if (first.length() != second.length()) {
            System.out.println(false);
        }

        char[] firstArr = first.toCharArray();
        char[] secArr = second.toCharArray();

        Arrays.sort(firstArr);
        Arrays.sort(secArr);

        System.out.println(Arrays.equals(firstArr, secArr));
    }

    private static void removeDuplicateChars(String in) {
        System.out.println(in.chars().mapToObj(value -> String.valueOf((char) value))
                .distinct().collect(Collectors.joining()));
    }

    private static void findVowelsAndConsonants(String in) {
        int v = 0, c = 0;
        in = in.toLowerCase();
        for (int i = 0; i < in.length(); i++) {
            char letter = in.charAt(i);

            if (letter >= 'a' && letter <= 'z') {
                if (letter == 'a' || letter == 'e' || letter == 'i' || letter == 'o' || letter == 'u') {
                    v++;
                } else {
                    c++;
                }
            }
        }
        System.out.println("vowels " + v + "----------------" + "consonants: " + c);

    }

    private static void palindromeString(String in) {
        String rev = IntStream.iterate(in.length() - 1, i -> i >= 0, i -> i - 1)
                .mapToObj(i -> String.valueOf(in.charAt(i))).collect(Collectors.joining());
        System.out.println(in.equals(rev));

        /*Old style*/
        char[] arr = in.toCharArray();
        StringBuilder builder = new StringBuilder();
        for (int i = in.length() - 1; i >= 0; i--) {
            builder.append(arr[i]);
        }
        System.out.println(builder);
    }

    private static void countDigits(int num) {
//        algo 1 = modulo 10 find remainder and counter
//        algo 2
        int count = Integer.valueOf(num).toString().length();
        System.out.println(count);
    }

    public static void reverse(int num) {
        int org = num, remainder, rev = 0;

        while (num != 0) {
            remainder = num % 10;
            rev = rev * 10 + remainder;
            num /= 10;
        }

        System.out.println("Reverse num is : " + rev);
    }

    static int factorial(int num) {
        int fact = 1;
        for (int i = 1; i <= num; ++i) {
            fact = fact * i;
        }

        return fact;
    }


    public static void strong(int num) {
        int org = num, remainder, sum = 0;
        while (num != 0) {
            remainder = num % 10;
            sum = sum + factorial(remainder);
            num /= 10;
        }
        if (org == sum) {
            System.out.println("strong");
        } else {
            System.out.println("not strong");
        }
    }

    public static void armstrong(int num) {
        int orgNum = num, remainder, res = 0;

        while (num != 0) {
            remainder = num % 10;
            res += (int) Math.pow(remainder, 3);
            num /= 10;
        }

        if (res == orgNum) {
            System.out.println("armstrong");
        } else {
            System.out.println("not armstrong");
        }
    }

    public static void palindrome(int num) {
        int originalNum = num, remainder, reversed = 0;

        while (num != 0) {
            remainder = num % 10;
            reversed = reversed * 10 + remainder;
            num /= 10;
        }

        if (reversed == originalNum) {
            System.out.println("palindrome");
        } else {
            System.out.println("not palindrome");
        }
    }

    private static void rotateArrayLeft(int[] arr, int l) {
        System.out.println("--------------------------ProgramInterview.rotateArrayLeft----------------------------");
        int length = arr.length;
        int[] res = new int[length];

        for (int i = 0; i < length; i++) {
            res[(i - l + length) % length] = arr[i];
        }

        System.out.println(Arrays.toString(res));
        System.out.println();
    }

    public static void rotateArrayRight(int[] arr, int r) {
        System.out.println("-----------------------ProgramInterview.rotateArrayRight--------------------");

        int length = arr.length;
        int[] res = new int[length];

        for (int i = 0; i < length; i++) {
            res[(i + r) % length] = arr[i];
        }

        System.out.println(Arrays.toString(res));
    }
}