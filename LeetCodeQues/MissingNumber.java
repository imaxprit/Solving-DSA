package LeetCodeQues;

public class MissingNumber {

    public static int missingNumber(int nums[]) {

        int range = nums.length;
        int actualSum = (range * (range + 1)) / 2; 
        int currSum = 0;

        for (int i=0; i<nums.length; i++) {
            currSum = currSum + nums[i];
        }

        int ans = actualSum - currSum;
        return ans;

    }
    
    public static void main(String[] args) {
        
        int nums[] = {1, 4, 5, 0, 2};

        System.out.println("Missing Number is " + missingNumber(nums));
    }
}
