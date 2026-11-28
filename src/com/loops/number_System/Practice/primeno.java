package com.loops.number_System.Practice;

public class primeno {
    public static void main(String[] args) {
        int n = 1;
        boolean flag = true;
        for (int i = 2; i <= n/2; i++){
            if (n < 2) continue;
            if (n%i == 0){
                flag = false;
                break;
            }
        }
        if (flag) System.out.println(n);
    }
}
