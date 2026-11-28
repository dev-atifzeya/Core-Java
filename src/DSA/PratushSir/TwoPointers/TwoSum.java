package DSA.PratushSir.TwoPointers;

import java.util.Arrays;
import java.util.HashMap;

public class TwoSum {
    public static void main(String[] args) {
        int[] a = {2,7,11,15};
        int target = 18;
        int[] result = twoPointer(a, target);
        System.out.println(Arrays.toString(result));
    }

    public static int[] bruteForce(int[]a, int target){
        for (int i = 0; i < a.length; i++){
            for (int j = i+1; j < a.length; j++){
                if (a[i]+a[j] == target)   return new int[]{i,j} ;
            }
        }
        return new int[]{-1,-1};
    }

    public static int[] hashMap(int[]a, int target){

        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < a.length; i++) {
            int complement = target - a[i];
            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }
            map.put(a[i], i);
        }
        return new int[]{-1,-1};
    }

    public static int[] twoPointer(int[]a, int target){
        int left = 0;
        int right = a.length - 1;

        while (left < right) {
            int sum = a[left] + a[right];

            if (sum == target) {
                return new int[]{left,right} ;
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
        return new int[]{-1,-1};
    }
}
