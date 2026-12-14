package LeetCodeQues;

import java.util.*;

public class AddArraytoInt {

    public List<Integer> addToArrayForm(int num[], int k) {

        List<Integer> ans = new ArrayList<>();

        int p = num.length-1;

        int carry = 0;

        while (p>=0 || k>0) {
            int numval = 0;
            if(p >= 0) {
                numval = num[p];
            }

            int d = k%10;
            int sum = numval + d + carry;
            int digit = sum % 10;

            carry = sum / 10;
            ans.add(digit);

            p--;
            k = k / 10;
        }

        if (carry > 0) {
            ans.add(carry);
        }

        Collections.reverse(ans);

        return ans;
    }
    
    public static void main(String[] args) {

        int num[] = {1, 6, 9, 3};
        int k = 62;

        AddArraytoInt obj = new AddArraytoInt();

        List<Integer> ans = obj.addToArrayForm(num, k);

        System.out.println(ans);

    }
}
