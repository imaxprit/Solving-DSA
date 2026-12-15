package LeetCodeQues;

public class MedianOfTwoArr {
    
    public static double findMedianSortedArrays(int[] nums1, int[] nums2) {
        
        int[] ans = merge(nums1, nums2);

        if (ans.length%2 == 0) {
            double result = (double)(ans[ans.length/2] + ans[ans.length/2-1])/2;
            return result;
        } else {
            double result = (double)(ans[ans.length/2]);
            return result;
        }
    }

    public static int[] merge(int[] arr1, int[] arr2) {

        int ans[] = new int[arr1.length + arr2.length];

        int p1 = 0;
        int p2 = 0;
        int p3 = 0;

        while(p1<arr1.length || p2<arr2.length) {

            int val1 = p1<arr1.length ? arr1[p1] : Integer.MAX_VALUE;
            int val2 = p2<arr2.length ? arr2[p2] : Integer.MAX_VALUE;

            if (val1 < val2) {
                ans[p3] = val1;
                p1++;
            } else {
                ans[p3] = val2;
                p2++;
            }

            p3++;
        }

        return ans;
    }

    public static void main(String[] args) {


        int nums1[] = {1, 4, 7, 9};
        int nums2[] = {2, 5, 8};

        // System.out.println("Merged Arr = " + merge(nums1, nums2));
        System.out.println("Median of Mergerd Array is " + findMedianSortedArrays(nums1, nums2));
    }
}
