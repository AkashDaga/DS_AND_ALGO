package basic.maths.problem5;

import java.util.Scanner;

public class Solution {

    public static int largestDigit(int userInputNumber) {
        int largestNumber = 0;
        if(userInputNumber >= 0 && userInputNumber <= 5000) {
            while(userInputNumber > 0){
                int remainder = userInputNumber % 10;
                largestNumber = remainder > largestNumber ? remainder : largestNumber;
                userInputNumber = userInputNumber / 10;
            }
        } else {
            throw new IllegalArgumentException("The number should be >= 0 and <= 5000");
        }
        return largestNumber;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Please enter the number you want to check for palindrome ");
        int userInputNumber = scanner.nextInt();
        System.out.println("The largest digit in this number "+userInputNumber+" is "+largestDigit(userInputNumber));
    }
}
