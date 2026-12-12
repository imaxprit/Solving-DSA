package LeetCodeQues;

public class PalindromeNum {

    static boolean isPalindrome(int n) {
        // check number is negative then return false
        if (n < 0) {
            return false;
        }
        int orginalNum = n;
        int reverseNum = 0;
        while(n != 0) {
            int lastDigit = n % 10;
            reverseNum = reverseNum * 10 + lastDigit;
            n = n / 10;
        }
        if (reverseNum == orginalNum) {
            return true;
        } else {
            return false;
        }
    }
    
    public static void main(String[] args) {
        
        System.out.println(isPalindrome(121));
    }
}
