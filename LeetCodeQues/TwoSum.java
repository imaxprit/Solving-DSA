package LeetCodeQues;

import java.util.Arrays;

public class TwoSum {

    public static void main(String[] args) {
        
        int nums[] = {2, 3, 5, 7, 11};
        int target = 10;

        int ans[] = new int[2];

        for (int i=0; i<nums.length; i++) {
            for (int j=i+1; j<nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    ans[0] = i;
                    ans[1] = j;
                    break;
                }
            }
        }
        System.out.println("Ans is: " + Arrays.toString(ans)); 

        // System.out.println("Ans is: " + ans);
    }
}
