package org.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

public class Internal {

    public static void main(String[] args) {
        /*Program to print a pyramid*/
        int n = 8;
        for (int line = 0; line < n; line++) {
            StringBuilder sb = new StringBuilder("*");
            int spacesToAppendOnBothSides = n - line - 1;
            int starsToAppendOnBothSides = line;

            for (int idx = 0; idx < starsToAppendOnBothSides; idx++) {
                sb.insert(0, "*");  //appends to the beginning
                sb.append("*");     //appends to the end
            }
            for (int idx = 0; idx < spacesToAppendOnBothSides; idx++) {
                sb.insert(0, " ");
                sb.append(" "); //NOTE: You may exclude this line to avoid adding trailing spaces
            }
            System.out.println(sb.toString());
        }
        System.out.println("\n\n");
        System.out.println("-----Find duplicate word in a string using scanner-----");

/*    Scanner scanner = new Scanner(System.in);
    System.out.println("Please enter a sentence :");
    String str = scanner.nextLine();

    System.out.println("Please enter duplicated word :");
    String word = scanner.nextLine();*/

        String str = "Creating a java program in java online compiler", word = "java";

        String[] arr = str.split(" ");

        System.out.println("-------- Using stream ---------" +
                Arrays.stream(arr).collect(Collectors.groupingBy(s -> s.toString(), Collectors.counting()))
                        .get(word));
        Map<String, Integer> countDuplicatesMap = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {
            if (countDuplicatesMap.containsKey(arr[i])) {
                countDuplicatesMap.put(arr[i], countDuplicatesMap.get(arr[i]) + 1);
            } else {
                countDuplicatesMap.put(arr[i], 1);
            }
        }

        System.out.println("---conventional way---" + countDuplicatesMap.get(word));

        System.out.println("\n\n");
        System.out.println("---Find first non repeated character in a string---");

        String input = "swiss";
        for (char i : input.toCharArray()) {
            if (input.indexOf(i) == input.lastIndexOf(i)) {
                System.out.println("First non-repeated char is -" + i);
                break;
            }
        }

        /*ABC123$ -> CBA123$ - reverse string w/o changing special chars*/
        System.out.println("--------Reverse string only character----------");
        String tobeReversed = "t@o#b%eRe$ver^sed|";
        char[] strArr = tobeReversed.toCharArray();
        int left = 0, right = strArr.length - 1;

        while (left < right) {
            if (!Character.isLetter(strArr[left])) {
                left++;
            } else if (!Character.isLetter(strArr[right])) {
                right--;
            } else {
                char temp = strArr[left];
                strArr[left] = strArr[right];
                strArr[right] = temp;
                left++;
                right--;
            }
        }
        System.out.println(String.valueOf(strArr));

        System.out.println("\n-----------is fibonacci--------------");
        System.out.println("iterative---->" + isFibonacci(92));
        String isFibonacci =
                isFibonacciUsingMath(92) ? "Number is fibonacci" : "Number is not fibonacci";
        System.out.println("\niterative---->" + isFibonacci);

        List<String> names = new ArrayList<>() {{
            add("bla");
            add("clap");
        }};
        names.stream().collect(Collectors.joining(","));

        int[] emptyArr = {};
        int[] emptyArr2 = {};
        System.out.println(emptyArr + "" + emptyArr2);

        System.out.println("\n-----------is prime--------------");
        int primeNumber = 7;
        System.out.println(findPrimeNumbers(primeNumber) ? primeNumber + " is prime number" :
                primeNumber + " not a prime number");

        System.out.println("\n-----------is palindrome number--------------");
        isPalindromeNumber(121);
        isStringPalindrome("racecar");

        System.out.println("\n-----------is armstrong string--------------");
        isArmstrongNumber(1634);

        System.out.println("\n-----------factorial of a number--------------");
        factorialOfNUmber(4);

        System.out.println("\n-----------remove repeated elements from int array--------------");
        System.out.println(
                Arrays.toString(removeRepeatedElementsFromIntArray(new int[] {1, 5, 2, 3, 2, 5})));

        System.out.println("\n-----------remove repeated elements from String array--------------");
        System.out.println(" -----using stream----" +
                removeRepeatedElementsFromStringArray(new String[] {"bla", "foo", "arr", "bla"}));


        System.out.println("\n-----------remove zeros from int array--------------");
        int[] zerosArr = new int[] {1, 5, 0, 78, 23, 0, 4, 8, 32, 0};
        removeZeroFromArray(zerosArr);

        System.out.println("\n-----------findDuplicatesInString--------------");
        findDuplicatesInString("racecar");

        System.out.println("\n-----------reverseAnArrayInPlace--------------");
        reverseAnArrayInPlace(new int[] {1, 2, 3, 4, 8, 56, 47, 7, 22});

        System.out.println("\n-----------binarySearchOnIntArray--------------");
        binarySearchOnIntArray(new int[] {1, 2, 3, 4, 8, 56, 47, 7, 22}, 22);


        System.out.println("\n-----------binarySearchOnIntArray--------------");
        binarySearchOnIntArray(new int[] {1, 2, 3, 4, 8, 56, 47, 7, 22}, 22);

        System.out.println("\n-----------binarySearchOnIntArray--------------");
        checkAnagram("listen", "silent");

        System.out.println("\n-----------reverseNumber--------------");
        reverseNumber(1231);


        System.out.println("\n-----------firstUniqueCharacterOfAString--------------");
        firstUniqueCharacter("strings");

        System.out.println("\n-----------printPermutationsOfAString--------------");
        printPermutationsOfAString("abc", "");

        System.out.println("\n-----------reverseAStringInPlace--------------");
        reverseAStringInPlace("world");

        System.out.println("\n-----------checkIfStringIsRotation--------------");
        checkIfStringIsRotation("zxy", "xyz");

        System.out.println("\n-----------toggleString--------------");
        toggleString("jaVaTpoiNt");

        System.out.println("\n-----------testStringsImmutable--------------");
        testStringsImmutable();

        System.out.println("\n-----------noOfOccurrencesInAString--------------");
        noOfOccurrencesInAString("racecar", "r");

        List<Student> students = Arrays.asList(
                new Student(1, "Alice", 20),
                new Student(2, "Bob", 22),
                new Student(3, "Charlie", 19)
        );
        Map<String, Integer> sortedMap = students.stream()
                .sorted(Comparator.comparingInt(Student::getMarks).reversed()) // Sort by marks
                .collect(Collectors.toMap(
                        Student::getName, // Key: Name
                        Student::getMarks, // Value: Marks
                        (oldValue, newValue) -> oldValue, // Merge function (not used here)
                        TreeMap::new // Preserve sorting order
                ));

        System.out.println(sortedMap);

        System.out.println("-----------rotateFunction---------------");
        rotateFunction();

        System.out.println("""
        Integer Replacement
        Medium
        Topics
        Companies
        Given a positive integer n, you can apply one of the following operations:
                
        If n is even, replace n with n / 2.
        If n is odd, replace n with either n + 1 or n - 1.
        Return the minimum number of operations needed for n to become 1.""");

        integerReplacement();

        System.out.println("----------findSumOfCombinationsEqualsToANumber-------------");
        findSumOfCombinationsEqualsToANumber();

        System.out.println("----------stringReverseRecursion-------------");
        stringReverseRecursion("awesome world");

        System.out.println("----------stringReverseRecursion-------------");
//    combinationsOfWordsInSentence("","humpty dumpty sat");


        System.out.println("----------stringReverseRecursion-------------");
        reverseConsecutiveAdjacentElement(new int[]{1,5,3,6,9,7,1});

        System.out.println("----------printSubarrays-------------");
        int[] array = {1, 2, 3};
        printSubarrays(array, 0, 0);

        System.out.println("----------addNumAndStoreInCorrectPosition-------------");
        addNumAndStoreInCorrectPosition(new int[]{3,8,12}, 5);

        System.out.println("----------finding k-beauty-------------");
        findKBeauty();

        System.out.println("----------mergeSort-------------");
        int[] ints = new int[]{1,5,3,6,9,7,1};
        mergeSort(ints, 0, ints.length-1);
        System.out.println(Arrays.toString(ints));

    }

    private static void mergeSort(int[] arr, int si, int ei) {
        if (si>= ei){
            return;
        }
        int mid= si + (ei-si)/2;
        mergeSort(arr, si, mid);
        mergeSort(arr, mid+1, ei);
        conquer(arr, si, mid, ei);
    }

    private static void conquer(int[] arr, int si, int mid, int ei) {
        int idX = si, idY = mid+1, index = 0;
        int[] merger = new int[ei-si+1];

        while (idX <= mid && idY<=ei){
            if (arr[idX] <= arr[idY]){
                merger[index++]= arr[idX++];
            }else {
                merger[index++]= arr[idY++];
            }
        }
        /*rest of the element put it in array*/
        while (idX <= mid){
            merger[index++]= arr[idX++];
        }

        while ( idY<=ei){
            merger[index++]= arr[idY++];
        }

        for (int i = 0, j = si; i < merger.length; i++, j++) {
            arr[j]= merger[i];
        }
    }

    private static void findKBeauty() {
        int num = 555, kBeauty = 0, k = 1;
        String str = String.valueOf(num);

        for (int i = 0; i<= str.length()-k; i++) {
            int val = Integer.parseInt(str.substring(i, i + k));
            if (val != 0) {
                if (num % val == 0) {
                    kBeauty++;
                }
            }
        }
        System.out.println(kBeauty);
    /*The k-beauty of an integer num is defined as the number of substrings of num when it is read as a string that meet the following conditions:
•	It has a length of k.
•	It is a divisor of num.
Given integers num and k, return the k-beauty of num.
Note:
•	Leading zeros are allowed.
•	0 is not a divisor of any value.
A substring is a contiguous sequence of characters in a string.
////////////////////////
Example 1:
Input: num = 240, k = 2
Output: 2
Explanation: The following are the substrings of num of length k:
- "24" from "240": 24 is a divisor of 240.
- "40" from "240": 40 is a divisor of 240.
Therefore, the k-beauty is 2.
//////////////////////
Example 2:
Input: num = 430043, k = 2
Output: 2
Explanation: The following are the substrings of num of length k:
- "43" from "430043": 43 is a divisor of 430043.
- "30" from "430043": 30 is not a divisor of 430043.
- "00" from "430043": 0 is not a divisor of 430043.
- "04" from "430043": 4 is not a divisor of 430043.
- "43" from "430043": 43 is a divisor of 430043.
Therefore, the k-beauty is 2.*/
    }

    private static void addNumAndStoreInCorrectPosition(int[] ints, int k) {
    /*{3,8,12} - input int n as 5
    3,5,8,12
    int n as 9
    3,8,9,12

    2,3,8,12*/

        int[] res = new int[ints.length+1];

        for (int i = 0; i < ints.length ; i++) {
            res[i] = ints[i];
        }
        res[ints.length] = k;
        System.out.println(Arrays.toString(res));
        for (int i = 0; i < res.length - 1; i++) {
            for (int j = i + 1; j < res.length; j++) {
                if (res[i] > res[j]) {
                    int tmp = res[i];
                    res[i] = res[j];
                    res[j] = tmp;
                }
            }
        }
        System.out.println(Arrays.toString(res));
    }

    public static void printSubarrays(int[] array, int start, int end) {
        // Base condition: If end index reaches the length of the array
        if (end == array.length) {
            return;
        }
        // If start index exceeds end index, move the end index one step forward
        else if (start > end) {
            printSubarrays(array, 0, end + 1);
        }
        // Print the subarray and move the start index one step forward
        else {
            System.out.print("[");
            for (int i = start; i <= end; i++) {
                System.out.print(array[i] + (i < end ? ", " : ""));
            }
            System.out.println("]");
            printSubarrays(array, start + 1, end);
        }
    }

    private static void reverseConsecutiveAdjacentElement(int[] ints) {
        System.out.println("Internal.reverseConsecutiveAdjacentElement");
        for (int i = 1; i < ints.length; i+=2) {
            int tmp = ints[i-1];
            ints[i-1] = ints[i];
            ints[i]= tmp;
        }
        System.out.println(Arrays.toString(ints));
    }

    private static void combinationsOfWordsInSentence(String prefix, String sentence) {
        // Split the sentence into words
        String[] words = sentence.trim().split("\\s+");

        // If there are no more words left, print the current prefix
        if (words.length == 0) {
            System.out.println(prefix.trim());
            return;
        }

        // Loop through each word, form a new sentence excluding the current word
        for (int i = 0; i < words.length; i++) {
            // Current word
            String currentWord = words[i];

            // Remaining sentence without the current word
            List<String> remainingWords = new ArrayList<>();
            for (int j = 0; j < words.length; j++) {
                if (j != i) {
                    remainingWords.add(words[j]);
                }
            }

            // Recursively call the method with the updated prefix and remaining words
            combinationsOfWordsInSentence(prefix + " " + currentWord, String.join(" ", remainingWords));

        }}


    private static void stringReverseRecursion(String in) {

        if (in.isEmpty()){
            return;
        }

        System.out.print(in.charAt(in.length()-1));

        stringReverseRecursion(in.substring(0,in.length()-1));
    }

    private static void findSumOfCombinationsEqualsToANumber() {
        int[] arr = {2, 4, 5, 1, 2, 3};
        int targetSum = 6;

        for (int i = 0; i < arr.length; i++) {
            recursiveArr(i, arr, new ArrayList<Integer>(), 0,targetSum);
        }
    }

    private static void recursiveArr(int currentIndex, int[] arr, ArrayList<Integer> usedNumbers, int sum, int targetSum){
        if (currentIndex >= arr.length){
            return;
        }

        sum += arr[currentIndex];
        usedNumbers.add(arr[currentIndex]);

        if (sum == targetSum){
            System.out.print(usedNumbers);
            return;
        }

        if (sum> targetSum){
            return;
        }

        for (int i = currentIndex+1; i< arr.length;i++) {
            recursiveArr(i, arr, new ArrayList<>(usedNumbers), sum, targetSum);
        }

    }


    private static void integerReplacement() {
        /*var n = 8, count = 0;*/ //'var' is not allowed in a compound declaratio
        int n = 4, count = 0; //'var' is not allowed in a compound declaratio
        while (n != 1) {
            if (n % 2 == 0) {
                n /= 2;
                count++;
            } else {
                n += 1;
            }
        }
        System.out.println(count);
    }

    private static void rotateFunction() {
        int[] arr = {4, 3, 2, 6, 8}, res = new int[arr.length];
        int sum = 0;
        /* step-1: point one index at a time
         *  step-2: multiply the current value with 0 and multiply the next index num by incrementing one*/
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++) {
                sum += arr[j] * j;
            }
            rotateArray(arr);
            res[i] = sum;
            sum = 0;
        }
        System.out.println(Arrays.toString(arr) + ":::" + Arrays.toString(res) + "- Highest sum : " +
                Arrays.stream(res).max().getAsInt());
    }

    public static void rotateArray(int[] arr) {
        int firstElement = arr[0];

        for (int i = 1; i < arr.length; i++) {
            arr[i - 1] = arr[i];
        }
        arr[arr.length - 1] = firstElement;
    }

    private static void noOfOccurrencesInAString(String in, String b) {

        String copy = in;
        int occurrence = in.length() - copy.replaceAll(b, "").length();
        System.out.println("occurrence : " + occurrence);

        char r = 'r';
        String l = "" + r;
        System.out.println(l);
    }

    private static void testStringsImmutable() {
        System.out.println("------------Internal.testStringsImmutable---------------");
        String a = "java";
        String b = a;

        System.out.println(a == b);

        a = a + "Better";
        System.out.println("a : " + a + " - b : " + b);
        System.out.println(a == b);//false means the original is not changed

        String x = "bla";
        String y = new String("bla");
        System.out.println("----compare with string literal with new String--- " + (x == y));
        System.out.println(x == y.intern());

        String test = "test";
        String t1 = test;
        String t2 = test;
        System.out.println(test + " : " + t1 + " : " + t2);
        test = "testing";
        System.out.println(test + " : " + t1 + " : " + t2);


    }

    private static void toggleString(String in) {
        char[] arr = in.toCharArray();
        for (int i = 0; i < arr.length; i++) {
            if (Character.isUpperCase(arr[i])) {
                arr[i] = Character.toLowerCase(arr[i]);
            } else {
                arr[i] = Character.toUpperCase(arr[i]);
            }
        }
        System.out.println(new String(arr));
    }

    private static void checkIfStringIsRotation(String a, String rotation) {
        String concatenated = a + a;
        System.out.println(a.contains(rotation) ? rotation + " given string is rotation of " + a :
                rotation + " given string is not rotation of " + a);
    }

    private static void reverseAStringInPlace(String str) {
        int left = 0;
        int right = str.length() - 1;
        char[] chars = str.toCharArray();

        while (left < right) {
            char tmp = chars[left];
            chars[left] = chars[right];
            chars[right] = tmp;
            left++;
            right--;
        }

        System.out.println(str = new String(chars));// assign and prints the value
    }

    private static void printPermutationsOfAString(String strings, String rest) {
        if (strings.length() <= 1) {
            System.out.print(rest + " ");
            return;
        }
        for (int i = 0; i < strings.length(); i++) {
            char ch = strings.charAt(i);

            String restOfThString = strings.substring(0, i) + strings.substring(i + 1);

            printPermutationsOfAString(restOfThString, rest + ch);
        }
    }

    public static void firstUniqueCharacter(String in) {
        for (char i : in.toCharArray()) {
            if (in.indexOf(i) == in.lastIndexOf(i)) {
                System.out.print(i);
//        break;
            }
        }
        System.out.println();
    }

    public static void reverseNumber(int num) {
        int copy = num, result = 0;

        while (copy != 0) {
            int remainder = copy % 10;
            result = result * 10 + remainder;
            copy /= 10;
        }
        System.out.println(result);
    }

    public static void checkAnagram(String a, String b) {
        if (a.length() != b.length()) {
            System.out.println("Length are not equal, cannot be anagram");
            return;
        }

        char[] aArr = a.toCharArray();
        char[] bArr = b.toCharArray();

        Arrays.sort(aArr);
        Arrays.sort(bArr);

        if (Arrays.equals(aArr, bArr)) {
            System.out.println("Strings are anagrams");
        } else {
            System.out.println("Strings are not anagrams");
        }
    }

    public static void binarySearchOnIntArray(int[] arr, int target) {
        Arrays.sort(arr);
        int res = -1, low = 0, high = arr.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] == target) {
                res = arr[mid];
            }

            if (arr[mid] < target) { //If target is greater, ignore left half
                low = mid + 1;
            } else {
                high = mid - 1; //If target is smaller, ignore right half
            }
        }
        System.out.println(res);
    }

    public static void reverseAnArrayInPlace(int[] arr) {
        int left = 0, right = arr.length - 1;
        while (left < right) {
            int tmp = arr[left];
            arr[left] = arr[right];
            arr[right] = tmp;
            left++;
            right--;
        }
        System.out.println(Arrays.toString(arr));
    }


    public static void findDuplicatesInString(String in) {
        System.out.println("---stream with map-----" + in.chars().mapToObj(ch -> (char) ch)
                .collect(Collectors.groupingBy(c -> c, Collectors.counting())).entrySet().stream()
                .filter(entry -> entry.getValue() > 1).toList());
    }

    private static void removeZeroFromArray(int[] zerosArr) {
        int totalLengthOfValidIdxArr = 0;
        for (int i = 0; i < zerosArr.length; i++) {
            if (zerosArr[i] != 0) {
                totalLengthOfValidIdxArr++;
            }
        }
        int[] validIndexes = new int[totalLengthOfValidIdxArr];
        for (int i = 0, index = 0; i < zerosArr.length; i++) {
            if (zerosArr[i] != 0) {
                validIndexes[index++] = i;
            }
        }

        int[] resArr = new int[validIndexes.length];
        for (int i = 0; i < validIndexes.length; i++) {
            resArr[i] = zerosArr[validIndexes[i]];
        }
        System.out.println(Arrays.toString(resArr));
    }

    private static String removeRepeatedElementsFromStringArray(String[] arr) {
        System.out.println("---using set ----" + new HashSet<>(Arrays.stream(arr).toList()));
        return Arrays.toString(Arrays.stream(arr).distinct().toArray(String[]::new));
    }

    private static int[] removeRepeatedElementsFromIntArray(int[] ints) {
        int[] arr = Arrays.stream(ints).distinct().boxed().mapToInt(Integer::intValue).toArray();

        Set<Integer> uniqueElement = new HashSet<>(Arrays.stream(ints).boxed().toList());
        System.out.println("---using set ---" + uniqueElement);

        int[] nonDuplicateArr = new int[ints.length - 1];
        int index = 0;
        for (int i = 0; i < ints.length; i++) {
            boolean isDuplicate = false;
            for (int j = ints.length - 1; j > i; j--) {
                if (ints[i] == ints[j]) {
                    isDuplicate = true;
                    break;
                }
            }

            if (!isDuplicate) {
                nonDuplicateArr[index++] = ints[i];
            }
        }

        System.out.println(
                "-----manual way----" + Arrays.toString(Arrays.copyOf(nonDuplicateArr, index)));

        /*1,2,3,4,5,6,7 -> [2, 3, 4, 5, 6, 7, 1]*/

        int[] ints1 = new int[] {1, 2, 3, 4, 5, 6, 7};

        for (int i = 0; i < ints1.length - 1; i += 2) {

            int tmp = ints1[i];
            ints1[i] = ints1[i + 1];
            ints1[i + 1] = tmp;
        }
        System.out.println(Arrays.toString(ints1));

        String in = "international";
        Map<Character, Integer> frequencyMap = new LinkedHashMap<>();

        for (char c : in.toCharArray()) {
            if (frequencyMap.containsKey(c)) {
                frequencyMap.put(c, frequencyMap.get(c) + 1);
            } else {
                frequencyMap.put(c, 1);
            }
        }
        System.out.println(frequencyMap);

        for (char ch : in.toCharArray()) {
            if (in.indexOf(ch) == in.lastIndexOf(ch)) {
                System.out.println("first non repeated char: " + ch);
                break;
            }
        }
      /*  List<Student> students = Arrays.asList(
                new Student(1, "Alice", 20),
                new Student(2, "Bob", 22),
                new Student(3, "Charlie", 19)
        );*/
/*    Map<Integer, Student> sortedByName = students.stream()
        .sorted(Map.Entry.comparingByValue(Comparator.comparing(Student::getName)))
        .collect(Collectors.toMap(
            Map.Entry::getKey,
            Map.Entry::getValue,
            (oldValue, newValue) -> oldValue, // Merge function
            LinkedHashMap::new // Preserve insertion order
        ));*/

        String s = "2346789";
        System.out.println(s.chars().mapToObj(e -> Integer.valueOf(Character.toString(e))).sorted(
                Comparator.reverseOrder()).filter(num -> num % 2 == 0).toList());
        System.out.println(
                s.chars().mapToObj(e -> Integer.valueOf(Character.toString(e))).sorted(
                                Comparator.reverseOrder()).filter(num -> num % 2 == 0).mapToInt(Integer::intValue)
                        .sum());

//    System.out.println(Integer.valueOf(Character.toString(s.charAt(1))));

        return ints1;
    }

    private static void factorialOfNUmber(int num) {
        if (num <= 2) {
            System.out.println(num + " factorial of given number");
        }
        int res = 1;
        for (int i = 0; i < num; i++) {
            res = res * (num - i);
        }
        System.out.println(res);
    }

    private static void isArmstrongNumber(int input) {
        int pow = String.valueOf(input).length();
        String in = String.valueOf(input);
        int res = 0, copy = input;

        while (copy != 0) {
            int lastNum = copy % 10;
            res += Math.pow(lastNum, pow);
            copy /= 10;
        }

        System.out.println(res);
    }

    private static void isStringPalindrome(String input) {
        String res = "";
        for (int i = input.length() - 1; i >= 0; i--) {
            res += input.charAt(i);
        }
        System.out.println(res.equals(input) ? input + " is a string palindrome" :
                input + " is not a string palindrome");
    }

    private static void isPalindromeNumber(int num) {
        int result = 0, copy = num;

        while (copy != 0) {
            int remainder = copy % 10; //gives me last number
            copy /= 10; //removes the last number and gives the rest all
            result = result * 10 +
                    remainder; //multiply by 10 to and addition by remainder to reversing the number
        }

        System.out.println(
                num == result ? num + " is Palindrome number" : num + " is not a Palindrome number");
    }

    public static boolean findPrimeNumbers(int num) {
//    int[] arr = new int[num / 2 + 1];
//    for (int i = 1, index = 0; i < num; i++) {
        for (int j = 2; j < num / 2; j++) {
            if (num % j == 0) {
                return false;
            }
//      }
        }
        return true;
    }

    public static boolean isPerfectSquare(int num) {
        int sqrt = (int) Math.sqrt(num);
        return sqrt * sqrt == num;
    }

    public static boolean isFibonacciUsingMath(int num) {
        if (isPerfectSquare(5 * num * num + 4) || isPerfectSquare(5 * num * num - 4)) {
            return true;
        }
        return false;
    }

    public static boolean isFibonacci(int num) {
        int init = 0, next = 1, res = 0;

        for (int i = 0; i <= num; i++) {
            res = init + next;
            init = next;
            next = res;
            if (res == num) {
                return true;
            }
        }
        return false;
    }

}
/*
from triangles table find the data, if sides are matching with triangle name
select *
  case
       when t.side_a = t.side_b and t.side_b = t.side_c then 'equilateral'
       when t.side_a = t.side_b or t.side_b = t.side_c or t.side_a = t.side_c then 'Isosceles'
       else 'Scalene'
  end as triangle_name
from triangles

from triangles t
Find only second and 3rd highest product values from values product table. product_id and product_value
* SELECT DISTINCT * FROM product ORDER BY product_value DESC LIMIT 2 OFFSET 1
*

Two tables emp and emp address, if I write a mysql query to fetch few data from two tables w/o any condition, check below
select emp.name, emp.id, address.city from emp and address
*
*
*
*

You have a table of employees with id, name, email address, salary etc. Write an SQL query to print names of all the employees
 whose salary greater than or equal to the employee with first name “Rita”. Employee table —
  Column Names : Eid, Fname, Lname, Email, Salary

  SELECT Fname, Lname
FROM Employee
WHERE Salary >= (
    SELECT Salary
    FROM Employee
    WHERE Fname = 'Rita'
);

Now assume the salary has been moved to Salaries Table. Write an SQL query to print names of all the employees whose
salary greater than or equal to the employee with first name “Rita”. Employee table —
Column Names : Eid, Fname, Lname, Email . Salaries table — Column Names : Eid, Salary

SELECT E.Fname, E.Lname
FROM Employee E
JOIN Salaries S ON E.Eid = S.Eid
WHERE S.Salary >= (
    SELECT S2.Salary
    FROM Employee E2
    JOIN Salaries S2 ON E2.Eid = S2.Eid
    WHERE E2.Fname = 'Rita'
);

*
*/