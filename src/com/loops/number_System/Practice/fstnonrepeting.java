package com.loops.number_System.Practice;

import java.util.Arrays;

public class fstnonrepeting {
    public static void main(String[] args) {
        int n = 112244566;
        int count = 0;
        int temp = n;
        while (n > 0) {
            n = n / 10;
            count++;
        }
        n = temp;
        int[] a = new int[count];
        for (int i = count-1; i >= 0; i--) {
            int d = n % 10;
            n = n / 10;
            a[i] = d;
        }
        int i = 0, j = 1;
        while(j < count){
            if (a[j] != a[i] ){
                System.out.println(a[j]);
                return;
            }
            i++;j++;
        }
    }
}
