package LeetCodeQues;

public class RemoveElement {

    public static int removeElement(int nums[], int val) {

        int ptr = 0;

        for(int i=0; i<nums.length; i++) {
            if(nums[i] != val) {
                nums[ptr] = nums[i];
                ptr++;
            }
        }

        return ptr;
    }
    
    public static void main(String[] args) {
        
        int nums[] = {2, 6, 2, 1, 3, 4};

        System.out.println("Ans : " + removeElement(nums, 2));
    }
}
