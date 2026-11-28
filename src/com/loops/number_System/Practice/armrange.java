package com.loops.number_System.Practice;

public class armrange {
    public static void main(String[] args) {
        int n = 153;
        int temp = n;
        int count = 0;
        int sum = 0;
        while (n > 0) {
            n = n / 10;
            count++;
        }
        n = temp;
        while (n > 0) {
            int sq = 1;

            int d = n % 10;
            for (int i = 0; i < count; i++) {
                sq = sq * d;
            }
            System.out.println(sq);
            sum = sum + sq;
            n = n / 10;
        }
        if (temp == sum) System.out.println("yes");
    }
}
