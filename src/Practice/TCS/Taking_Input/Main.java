package Practice.TCS.Taking_Input;
import java.util.*;

public class Main {

    static class Input1 {
        String ip1;
        int ip2;
        String ip3;
        long ip4;

        public Input1(String ip1, int ip2, String ip3, long ip4) {
            this.ip1 = ip1;
            this.ip2 = ip2;
            this.ip3 = ip3;
            this.ip4 = ip4;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Input1[] ip = new Input1[n];

        for (int i = 0; i < n; i++) {

            String ip1 = sc.next();
            int ip2 = sc.nextInt();
            String ip3 = sc.next();
            long ip4 = sc.nextLong();

            ip[i] = new Input1(ip1, ip2, ip3, ip4);
        }

        // Print objects
        for (int i = 0; i < n; i++) {
            System.out.println(
                    ip[i].ip1 + " " +
                            ip[i].ip2 + " " +
                            ip[i].ip3 + " " +
                            ip[i].ip4
            );
        }
    }
}