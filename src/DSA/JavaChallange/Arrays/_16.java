package DSA.JavaChallange.Arrays;

public class _16 {
    public static void main(String[] args) {
        int[] a = {3, 2, 9, 2, 3, 8, 6, 2, 8, 4, 1, 4};
        for (int i = 0; i < a.length; i++) {
            int count = 1;
            if (a[i] == -1) continue;
            for (int j = i + 1; j < a.length; j++) {
                if (a[i] == a[j]) {
                    a[j] = -1;
                    count++;
                }
            }
            System.out.println(a[i] + " = " + count);
        }
    }
}
