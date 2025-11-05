package basic.string.problem1;

import java.util.*;
import java.util.stream.Collectors;

public class Solution {

    public static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Please Enter the String you want to reverse");
        String input = scanner.next();
        List<Character> charList = input.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.toList());
        reverseString(charList);
        System.out.println(charList);
    }

    private static void reverseString(List<Character> input) {
        int stratIndex = 0;
        int lastIndex = input.size() - 1;
        while(stratIndex < lastIndex){
            Character tempChar = input.get(lastIndex);
            input.set(lastIndex, input.get(stratIndex));
            input.set(stratIndex, tempChar);
            stratIndex++;
            lastIndex--;
        }
    }
}
