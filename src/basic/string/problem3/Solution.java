package basic.string.problem3;

import java.util.Scanner;

public class Solution {

    public static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Please Enter the number in String format");
        String input = scanner.next();
        String largestOddNumber = oddNumberFormation(input);
        System.out.println(largestOddNumber);
    }

    private static String oddNumberFormation(String input) {
        int ignoreLefPaddedZerosIndex = 0;
        for(int i = 0; i< input.length();i++){
            if(input.charAt(i) == '0'){
                ignoreLefPaddedZerosIndex++;
            } else {
                break;
            }
        }

        input = input.substring(ignoreLefPaddedZerosIndex);
        String largestOddNumber = "";
        for(int i=input.length()-1; i >= 0;i--){
            if(Character.isDigit(input.charAt(i))){
                if ((input.charAt(i) - '0') % 2 != 0)
                    return input.substring(0, i+1);
            }
        }
        return largestOddNumber;
    }


}
