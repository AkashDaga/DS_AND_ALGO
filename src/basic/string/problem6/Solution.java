package basic.string.problem6;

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

        int index = rotateString(firstInput, secondInput);
        String message = index == -1 ? "No" : "yes " + index + " rotations will be needed";
        System.out.println(" will we be able to rotate " + firstInput + " and make it " + secondInput + " ? -> " + message);
    }

    private static int rotateString(String firstInput, String secondInput) {
        String parentString = secondInput + secondInput;

        if (firstInput.length() != secondInput.length())
            return -1;

        if (parentString.contains(firstInput)) {
            return  (secondInput.length() - parentString.indexOf(firstInput)) % secondInput.length();
        } else {
            return -1;
        }
    }
}
