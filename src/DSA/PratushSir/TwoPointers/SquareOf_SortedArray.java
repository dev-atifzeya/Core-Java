package DSA.PratushSir.TwoPointers;

import java.util.Arrays;
import java.util.Vector;

public class SquareOf_SortedArray {
    public static void main(String[] args) {
        int[] arr = {-7, -3, 2, 3, 11};
        int[] a = square1(arr);
        System.out.println(Arrays.toString(a));
    }

    public static void square(int[] arr) {
        Vector<Integer> a = new Vector<>();
        Vector<Integer> b = new Vector<>();
        for (int n : arr) {
            if (n < 0)
                a.add(n * n);
            else
                b.add(n * n);
        }
        Vector<Integer> result = new Vector<>();

        int x = a.size() - 1;
        int y = 0;

        while (x >= 0 && y < b.size()) {
            if (a.get(x) <= b.get(y)) {
                result.add(a.get(x));
                x--;
            } else {
                result.add(b.get(y));
                y++;
            }
        }
        while (x >= 0) {
            result.add(a.get(x));
            x--;
        }
        while (y < b.size()) {
            result.add(b.get(y));
            y++;
        }
        System.out.println(result);
    }

    public static int[] square1(int[] nums) {

        int n = nums.length;
        int[] ans = new int[n];
        int left = 0;
        int right = n - 1;
        int k = n - 1;

        while (left <= right) {

            int leftSquare = nums[left] * nums[left];
            int rightSquare = nums[right] * nums[right];

            if (leftSquare > rightSquare) {
                ans[k] = leftSquare;
                left++;
            } else {
                ans[k] = rightSquare;
                right--;
            }
            k--;
        }
        return ans;
    }
}