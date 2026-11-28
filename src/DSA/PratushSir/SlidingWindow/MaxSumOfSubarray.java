package DSA.PratushSir.SlidingWindow;

public class MaxSumOfSubarray {
    public static void main(String[] args) {
        int[] a = {1, 9, 5, 4, 5, 8, 3, 11};
        int k = 3;
        int sum = 0;
        int maxSum = 0;
        for (int i = 0; i < k; i++) {
            sum += a[i];
        }
        maxSum= sum;
        for (int i = k; i < a.length; i++) {
            sum = sum - a[i-k] + a[i];
            if (maxSum < sum){
                maxSum = sum;
            }
        }
        System.out.println(maxSum);
    }
}

