package DSA.PratushSir.TwoPointers;

import java.util.Arrays;

public class ReverseArray {
    public static void main(String[] args) {
        int[] a = {6, 5, 4, 3, 2, 1, 0};
        int n = a.length;
        int left = 0, right = n - 1;
        while (left < right){
            int temp = a[left];
            a[left] = a[right];
            a[right] = temp;
            left++; right--;
        }
        System.out.println(Arrays.toString(a));
    }
}
