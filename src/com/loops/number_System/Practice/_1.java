package com.loops.number_System.Practice;

import java.util.Scanner;

public class _1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int v  = sc.nextInt();
        int w = sc.nextInt();

        if (w > 4*v && w < 2*v && w%2 != 0){
            System.out.println("-1");
            return;
        }

        int x = 0, y = 0;
        y = (w-2*v)/2;
        x = v - y;
        System.out.println(x + " " + y);
    }
}
