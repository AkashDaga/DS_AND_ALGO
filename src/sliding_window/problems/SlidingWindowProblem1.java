package sliding_window.problems;

public class SlidingWindowProblem1 {
    public static void main(String[] args) {
        int[] nums = {1, 12, -5, -6, 50, 3};
        int k = 4;

        System.out.println(findMaxAverage(nums, k));
    }

    public static double findMaxAverage(int[] nums, int k) {
        int size = nums.length;
        double windowSum = 0.0;

        //compute the first window
        for(int i = 0; i < k; i++){
            windowSum = windowSum + nums[i];
        }
        double maxSum = windowSum;


        /**
         * input is this [ 1, 12, -5, -6, 50, 3 ]
         * as we have calculated for [ 1, 12 ,-5 , -6 ] this now the sliding window will slide
         * as it slides it the first pointer of sliding window will point to 12 now instead of 1 and
         * last pointer will point to 50 instead of -6, so from the window sum if we can subtract the value of previous
         * 1st pointer which is 1 and add the value of new last pointer which is 50, we will be able to get the new window
         * sum, without reiterating the array again.
          */
        for(int i = k; i < size ; i++){
            windowSum = windowSum - nums[i-k] + nums[i];
            maxSum = Math.max(windowSum, maxSum);
        }

        return maxSum / k;
    }
}
