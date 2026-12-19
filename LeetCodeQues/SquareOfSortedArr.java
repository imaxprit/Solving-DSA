package LeetCodeQues;

import java.util.Arrays;

public class SquareOfSortedArr {

    public static int[] sortedArrays(int nums[]) {

        int ans[] = new int[nums.length];
        int start = 0;
        int end = nums.length-1;
        int ptr = ans.length-1;

        while (start <= end) {
            int ss = nums[start] * nums[start];
            int es = nums[end] * nums[end];

            if (ss > es) {
                ans[ptr] = ss;
                start++;
            } else {
                ans[ptr] = es;
                end--;
            }

            ptr--;
        }

        return ans;
    }
    
    public static void main(String args[]) {

        int nums[] = {-7, -4, 3, 0, 1, 2};
        String ans = Arrays.toString(sortedArrays(nums));

        System.out.println("Answer = " + ans);
    }
}
