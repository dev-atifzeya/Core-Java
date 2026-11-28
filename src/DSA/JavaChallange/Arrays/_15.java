package DSA.JavaChallange.Arrays;

public class _15 {
    public static void main(String[] args) {
        int[] a = {2,6,5,4,8,6,2,8,9};
        int b = 2;
        for (int i = a.length-1; i >= 0; i--){
            if (a[i] == b){ System.out.println(i);
            break;}
        }
    }
}
