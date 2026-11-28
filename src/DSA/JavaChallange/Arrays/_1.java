package DSA.JavaChallange.Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class _1 {
    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
        char[] a = new char[5];
        System.out.println("Enter the characters");
        for (int i = 0; i < a.length; i++) {
            a[i] = scr.next().charAt(0);
        }
        System.out.println(Arrays.toString(a));
        int i = 0, j = a.length-1;
        while (i < j) {
            char temp = a[i];
            a[i] = a[j];
            a[j] = temp;
            i++;j--;
        }
        System.out.println(Arrays.toString(a));
    }
}
