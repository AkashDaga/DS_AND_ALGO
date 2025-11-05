package basic.string.problem4;

import java.util.Arrays;
import java.util.Scanner;

public class Solution {
    public static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Please Enter how many strings you want to compare: ");
        int input = scanner.nextInt();
        System.out.println();
        String[] inputString = new String[input];

        for(int i=1;i<= input;i++){
            System.out.println("please enter the "+i+" string ");
            inputString[i-1] = scanner.next();
            System.out.println();
        }
        String largestPrefix = largestPrefix(inputString);
        System.out.println("largest prefix of the string "+largestPrefix);
    }

    private static String largestPrefix(String[] inputString) {
        Arrays.sort(inputString);
        String firstString = inputString[0];
        String lastString = inputString[inputString.length - 1];

        String largestPrefix = "";
        for(int i=0; i<firstString.length();i++){
            if(firstString.charAt(i) == lastString.charAt(i)){
                largestPrefix = largestPrefix + firstString.charAt(i);
            } else {
                break;
            }
        }

        return largestPrefix;
    }


}
