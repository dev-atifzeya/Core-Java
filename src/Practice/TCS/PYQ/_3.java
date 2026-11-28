package Practice.TCS.PYQ;
import java.util.*;

public class _3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        char[] a = new char[n];
        HashMap<Character, Integer> map = new HashMap<>();

        // Store characters and count frequency
        for (int i = 0; i < n; i++) {
            a[i] = sc.next().charAt(0);
            map.put(a[i], map.getOrDefault(a[i], 0) + 1);
        }

        // Find first character having odd frequency
        for (int i = 0; i < n; i++) {
            if (map.get(a[i]) % 2 != 0) {
                System.out.println(a[i]);
                return;
            }
        }
        System.out.println("All are even");
    }
}