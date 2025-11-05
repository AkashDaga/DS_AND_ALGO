package basic.string.problem7;

import java.util.Arrays;
import java.util.Scanner;

public class Solution {
    public static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Please Enter The First String: ");
        String firstInput = scanner.next();
        System.out.println();

        System.out.print("Please Enter The Second String: ");
        String secondInput = scanner.next();
        System.out.println();

        boolean isAnagram = isAnagram(firstInput, secondInput);
        System.out.println("is " + firstInput + " and " + secondInput + " are anagram of each other -> " + isAnagram);
    }

    private static boolean isAnagram(String firstInput, String secondInput) {
        char[] sortedFirstInput = firstInput.toCharArray();
        char[] sortedSecondInput = secondInput.toCharArray();

        Arrays.sort(sortedFirstInput);
        Arrays.sort(sortedSecondInput);

        return Arrays.toString(sortedFirstInput).equals(Arrays.toString(sortedSecondInput));
    }

    private static boolean isAnagramOptimised(String firstInput, String secondInput) {
        if (firstInput.length() != secondInput.length())
            return false;

        int[] count = new int[26];
        for (int i = 0; i < firstInput.length(); i++) {
            count[firstInput.charAt(i) - 'a']++;
            count[secondInput.charAt(i) - 'a']--;
        }

        for (int c : count) {
            if (c != 0) {
                return false;
            }
        }

        return true;

    }


}
