package DSA.PratushSir.TwoPointers;
import java.util.Arrays;

public class RemoveDuplicate_SortedArray {
    public static void main(String[] args) {
        int[] arr = {10, 10, 10, 20, 30, 30, 40};
        removeDuplicate(arr);
    }

    public static void removeDuplicate(int[] arr) {
        int a = 0;
        int b = 1;
        int count = 0;
        int n = arr.length;
        Arrays.sort(arr);

        System.out.println("New array is : " + Arrays.toString(arr));
        System.out.println("No. od unique ele = " + count);
    }
}
