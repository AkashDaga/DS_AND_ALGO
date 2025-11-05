package basic.string.problem5;

import com.sun.source.tree.Tree;

import java.lang.reflect.Array;
import java.net.Inet4Address;
import java.util.*;

public class Solution {
    public static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Please Enter The First String: ");
        String firstInput = scanner.next();
        System.out.println();

        System.out.print("Please Enter The Second String: ");
        String secondInput = scanner.next();
        System.out.println();

        boolean isIsomorphic = isIsomorphic(firstInput, secondInput);
        System.out.println(" is " + firstInput + " and " + secondInput + " is isomorphic? " + isIsomorphic);
    }

    /**
     * @param firstInput
     * @param secondInput
     * @return
     */
    private static boolean isIsomorphic(String firstInput, String secondInput) {
        if (firstInput.length() != secondInput.length())
            return false;

        String firstInputEncoded = encodeString(firstInput);
        String secondInputEncoded = encodeString(secondInput);

        return firstInputEncoded.equals(secondInputEncoded);

    }

    private static String encodeString(String input) {
        HashMap<Character, Integer> codecMap = new HashMap<>();
        int currentCodecValue = 0;
        StringBuilder encodedString = new StringBuilder();
        for (int i = 0; i < input.length(); i++) {
            if(!codecMap.containsKey(input.charAt(i))){
                codecMap.put(input.charAt(i), currentCodecValue++);
            }
            encodedString.append(codecMap.get(input.charAt(i)));
        }
        return encodedString.toString();
    }
}
