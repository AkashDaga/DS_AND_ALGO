package sliding_window.problems;

import java.util.HashMap;
import java.util.HashSet;

public class Sample {
    public static void main() {
        int[] nums = {1, 1, 1, 1};
        System.out.println(findLHS(nums));
    }

    public static int findLHS(int[] nums) {
        HashMap<Integer, Integer> frequencies = new HashMap<>();

        for (int num : nums){
            frequencies.put(num, frequencies.getOrDefault(num, 0)+1);
        }

        int maxLength = 0;
        for(int num: frequencies.keySet()){
            if(frequencies.containsKey(num+1)){
                int harmoniusArrayLength = frequencies.get(num) + frequencies.get(num+1);
                maxLength = Math.max(harmoniusArrayLength, maxLength);
            }
        }
        return maxLength;
    }
}
