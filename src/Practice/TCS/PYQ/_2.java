package Practice.TCS.PYQ;

import java.util.Scanner;

public class _2 {
//    public static void main(String[] args) {
//        Scanner scr = new Scanner(System.in);
//        int n = scr.nextInt();
//        int[] a = new int[n];
//        for (int i = 0; i < n; i++) {
//            a[i] = scr.nextInt();
//        }
//        int count = 1;
//        for (int i = 1; i < n; i++) {
//            boolean flag = true;
//            for (int j = 0; j < i; j++) {
//                if (a[i] <= a[j]) {
//                    flag = false;
//                    break;
//                }
//            }
//            if (flag)    count++;
//        }
//        System.out.println(count);
//    }

    public static void main(String[] args) {
            Scanner scr = new Scanner(System.in);
            int n = scr.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = scr.nextInt();
            }
            int count = 1;
            int max = a[0];
            for (int i = 1; i < n; i++) {
                if (a[i] > max) {
                    max = a[i];
                    count++;
                }
            }
            System.out.println(count);
        }
    }

