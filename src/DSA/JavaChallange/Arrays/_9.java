package DSA.JavaChallange.Arrays;

public class _9 {
    public static void main(String[] args) {
        int[] a = {1,2,3,4,5,6,7,8,9};
        int sum = 0;
        for (int i = 0; i < a.length; i++){
            if(i != 0 && i%2==0) sum += a[i];
        }
        System.out.println(sum);
    }
}
