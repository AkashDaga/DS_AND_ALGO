package basic.string.problem2;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Solution {

    public static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Please Enter the String you want to reverse");
        String input = scanner.next();
        System.out.println(isPalindrome(input));
    }

    private static boolean isPalindrome(String userInput) {
        int startIndex = 0;
        int lastIndex = userInput.length() - 1;
        char[] reversedString = new char[userInput.length()];
        while (startIndex <= lastIndex) {
            reversedString[startIndex] = userInput.charAt(lastIndex);
            reversedString[lastIndex] = userInput.charAt(startIndex);
            lastIndex--;
            startIndex++;
        }
        return userInput.equals(String.valueOf(reversedString));
    }
}
