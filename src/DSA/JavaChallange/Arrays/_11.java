package DSA.JavaChallange.Arrays;

public class _11 {
    public static void main(String[] args) {
        int[] a = {1, 3, 9, 5, 6, 7, 11, 8, 6, 23, 56};
        int j = 0;
        for (int n : a) {
            if (n <= 0) continue;
            boolean flag = true;
            for (int i = 2; i < n / 2; i++) {
                if (n % i == 0) {
                    flag = false;
                    break;
                }
            }
            if (flag) System.out.print(n + " ");
        }
    }
}
