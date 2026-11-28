package Practice.TCS.Taking_Input;

import java.util.ArrayList;
import java.util.Scanner;

public class input {
//               Dynamic Input Of Array
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter the size of array");
//        int n = sc.nextInt();
//        int[] arr = new int[n];
//        ArrayList<Integer> al = new ArrayList<>();
//        for (int i = 0; i < arr.length; i++){
//            System.out.println("Enter the ele");
//            arr[i] = sc.nextInt();
//            al.add(sc.nextInt());
//        }
//        for (int a : arr){
//            System.out.print(a + " ");
//        }
//        sc.close();
//    }

//    With Spaces/Comma <1 2 3 4 5, 1,2,3,45>
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        String str = sc.nextLine();
//        String[] s = str.split(" ");
//        int[]a = new int[s.length];
//        ArrayList<Integer> al = new ArrayList<>();
//        for (int i = 0; i < a.length; i++){
//            a[i] = Integer.parseInt(s[i]);
//            al.add(Integer.parseInt(s[i]));
//        }
//        for (int num : a){
//            System.out.print(num + " ");
//        }
//        sc.close();
//    }

//                 {1,2,3,4,5}
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        String str = sc.nextLine();
//        if (str.startsWith("{") && str.endsWith("}")){
//            str = str.substring(1,str.length()-1);
//        }
//        String[] s = str.split(",");
//        ArrayList<Integer> al = new ArrayList<>();
//        for (int i = 0; i < s.length; i++){
//             al.add(Integer.parseInt(s[i]));
//        }
//                for (int num : al){
//            System.out.print(num + " ");
//        }
//        sc.close();
//    }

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
}




