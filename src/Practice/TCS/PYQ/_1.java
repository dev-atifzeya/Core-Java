package Practice.TCS.PYQ;

import java.util.Scanner;

public class _1 {
    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
        String str = scr.next();
        int star = 0, hash = 0;
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch == '*')
                star++;
            else if (ch == '#')
                hash++;
        }
        System.out.print(star - hash);
    }
}
