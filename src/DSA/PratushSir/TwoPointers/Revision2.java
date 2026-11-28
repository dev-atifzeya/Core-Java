package DSA.PratushSir.TwoPointers;

import java.util.Arrays;

public class Revision2 {
    public static void main(String[] args) {

        int[] a = {2, 5, 6, 7, 9};
//      System.out.println(Arrays.toString(twoSum(a, 12)));

        int[] b = {4, 2, 0, 6, 0, 0, 8};
//        System.out.println(Arrays.toString(moveZero(b)));

        int[] c = {1, 1, 5, 5, 7, 7, 8, 9};
//        removeDuplicate(c);

        int[] d = {-3, -1, 0, 4, 7};
        squareOf(d);

        int[] e = {3, 6, 7, 11};
        int[] f = {2, 5, 6, 8, 15};
        mergeArray(e,f);
    }

    public static void mergeArray(int[] e, int[] f) {
        int[] ans = new int[e.length + f.length];
        int i = 0;
    }

    public static void squareOf(int[] d) {
        int n = d.length;
        int left = 0, right = n - 1, k = n - 1;
        int[] ans = new int[n];
        while (left < right) {
            int leftSquare = d[left] * d[left];
            int rightSquare = d[right] * d[right];

            if (leftSquare > rightSquare) {
                ans[k] = leftSquare;
                left++;
            } else {
                ans[k] = rightSquare;
                right--;
            }
            k--;
        }
        System.out.println(Arrays.toString(ans));
    }

    public static void removeDuplicate(int[] c) {
        int i = 0, j = 1;
        while (j < c.length) {
            if (c[j] != c[i]) {
                c[i + 1] = c[j];
                i++;
            }
            j++;
        }
        System.out.println(Arrays.toString(c));
    }

    public static int[] moveZero(int[] b) {
        int i = 0, j = 0;
        while (j < b.length) {
            if (b[j] != 0) {
                int temp = b[j];
                b[j] = b[i];
                b[i] = temp;
                i++;
            }
            j++;
        }
        return b;
    }

    public static int[] twoSum(int[] a, int target) {
        int left = 0, right = a.length - 1;
        while (left < right) {
            int sum = a[left] + a[right];

            if (sum == target)
                return new int[]{left, right};
            else if (sum < target)
                left++;
            else right--;
        }
        return new int[]{-1, -1};
    }
}
