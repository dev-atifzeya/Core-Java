package DSA.PratushSir.TwoPointers;

import java.util.Arrays;

public class MoveZeroes {
//    public static void main(String[] args) {
//        int[] a = {5, 4, 0, 9, 0, 8, 0, 2, 6, 0};
//        int n = a.length;
//        int j = 0;
//        for (int i = 0; i < n; i++){
//            if (a[i] != 0){
//                int temp = a[i];
//                a[i]=a[j];
//                a[j]=temp;
//                j++;
//            }
//        }
//        System.out.println(Arrays.toString(a));
//    }








































    public static void main(String[] args) {
        int[] a = {5, 4, 0, 9, 0, 8, 0, 2, 6, 0};
        int j = 0;
        for (int i = 0; i < a.length-1; i++){
            if (a[i] != 0){
                int temp = a[i];
                a[i] = a[j];
                a[j] = temp;
                j++;
            }
        }
        System.out.println(Arrays.toString(a));
    }
}
