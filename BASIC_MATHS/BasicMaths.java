package BASIC_MATHS;

public class BasicMaths {

    // Print digits of a Number
    static void printDigits(int num) {
        while(num != 0) {
            int digit = num % 10;
            System.out.println(digit);
            num = num / 10;
        }
    }

    // Print count digits of a Number
    static void countDigits(int num) {
        int count = 0;
        while (num != 0) {
            int digit = num % 10;
            count++;
            num = num / 10;
        }
        System.out.println("Count Digit = " + count);
    }

    // Sum of digits of a Number
    static void sumOfDigit(int num) {
        int sum = 0;
        while (num != 0) {
            int digit = num % 10;
            sum = sum + digit;
            num = num / 10;
        }
        System.out.println("Sum of Digit is " + sum);
    }

    // Product of digits
    static void productOfDigit(int num) {
        int prodSum = 1;
        while (num != 0) {
            int digit = num % 10;
            prodSum = prodSum * digit;
            num = num / 10;
        }
        System.out.println("Product is " + prodSum);
    }

    // Reverse a Number
    static void reverseNum(int num) {
        int revNum = 0;
        // ans = ans * 10 + digit

        while (num != 0) {
            int digit = num % 10;
            revNum = revNum * 10 + digit;
            num = num / 10;
        }

        System.out.println("Reverse Number = " + revNum);
    }

    // Check Palindrome Number
    static boolean checkPalindrome(int num) {
        int originalNum = num;
        int revNum = 0;

        while (num != 0) {
            int digit = num % 10;
            revNum = revNum * 10 + digit;
            num = num / 10;
        }

        int reversedNum = revNum;

        if (originalNum == reversedNum) {
            System.out.println("It is a palindome");
            return true;
        } else {
            System.out.println("It is not a palindrome");
            return false;
        }
    }

    // Check Even or Odd
    static void printEvenOdd(int num) {
        if (num%2 == 0) {
            System.out.println(num + " is Even");
        } else {
            System.out.println(num + " is Odd");
        }
    }

    // Check Prime Number
    static boolean isPrimeOrNot(int num) {
        // approach 1st
        // for(int i=2; i<=num-1; i++) {
        //     if(num%i == 0) {
        //         // not a prime number
        //         System.out.println("Not a Prime Number");
        //         return false; 
        //     }
        // }

        // approach 2nd
        for(int i=2; i*i<=num; i++) {
            if (num%i == 0) {
                System.out.println("It is not a Prime Number");
                return false;
            }
        }

        System.out.println("It is a Prime Number");
        return true;
    }     

    // Get GCD of a Number
    static int getGCD(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        int ans = a;
        // System.out.println("GCD is " + ans);
        return ans;
    }

    // Get LCM of a Number 
    static int getLCM(int a, int b) {
        // LCM x HCF = a*b
        int hcf = getGCD(a, b);;
        int prod = a * b;
        int lcm = prod / hcf;

        // System.out.println("LCM is " + lcm);
        return lcm;
    }

    // factorial of a Number
    static void getFactorial(int n) {
        int fact = 1;
        for(int i=1; i<=n; i++) {
            fact = fact * i;
        }
        System.out.println("Factorial is " + fact);
    }

    // Armstrong Number
    static boolean isArmstrongNum(int num) {
        int sum = 0;
        int originalNum = num;
        while (num != 0) {
            int digit = num % 10;
            int cubeDigit = digit*digit*digit;
            sum = sum + cubeDigit;
            num = num / 10;
        }
        if (sum == originalNum) {
            return true;
        } else {
            return false;
        }
    } 

    public static void main(String[] args) {
        
        int num = 54;
        // System.out.println("Original Number : " + num);

        printDigits(num);
        // countDigits(num);
        // sumOfDigit(num);
        // productOfDigit(num);
        // reverseNum(num);
        // checkPalindrome(num);
        // printEvenOdd(num);
        // isPrimeOrNot(num);

        // getGCD(12, 18);
        // System.out.println("LCM = " + getLCM(12, 18));

        // getFactorial(5);
        // System.out.println(isArmstrongNum(153));

    }
}
