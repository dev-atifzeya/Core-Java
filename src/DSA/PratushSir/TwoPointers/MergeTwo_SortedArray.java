package DSA.PratushSir.TwoPointers;

import java.util.Arrays;

public class MergeTwo_SortedArray {

    public static void main(String[] args) {
        int[] a = {2,4,6,8,10};
        int[] b = {1,3,5,7,9};

        merge(a,b);
    }

    public static void merge(int[]a,int[]b){
        int[] c = new int[a.length + b.length];
        int x = 0, y = 0, z = 0;
        while (x < a.length && y < b.length){
            if (a[x] < b[y]){
                c[z++] = a[x++];
            }
            else {
                c[z++] = b[y++];
            }
        }
        if (x < a.length){
            c[z++] = a[x++];
        }
        if (y < b.length){
            c[z++] = a[y++];
        }
        System.out.println(Arrays.toString(a));
        System.out.println(Arrays.toString(b));
        System.out.println(Arrays.toString(c));
    }
}
