package DSA.PratushSir.TwoPointers;

import java.util.Arrays;
import java.util.Vector;

//ThreeSum(i + j + k) -> Target = 0
//Return all i,j,k (and no duplicate allowed)

public class ThreeSum_Target_0 {
    public static void main(String[] args) {
        int[] a = {1, 1, -1, 0, -1, 2, -2};
        Vector<Vector<Integer>> ans = threeSum(a);
        for (Vector<Integer> triplet : ans) {
            System.out.println(triplet);
        }
    }

    public static Vector<Vector<Integer>> threeSum(int[] a) {
        Arrays.sort(a);
        Vector<Vector<Integer>> result = new Vector<>();
        int n = a.length;
        for (int i = 0; i < n - 2; i++) {
            if (i > 0 && a[i] == a[i - 1]) continue;
            int left = i + 1;
            int right = n - 1;
            int target = -1 * a[i];
            while (left < right) {
                int sum = a[left] + a[right];
                if (a[left] + a[right] == target) {
                    Vector<Integer> triplets = new Vector<>();
                    triplets.add(a[i]);
                    triplets.add(a[left++]);
                    triplets.add(a[right--]);
                    result.add(triplets);
                    while (left < n && a[left] == a[left - 1]) left++;
                    while (left < right && a[right] == a[right + 1]) right--;
                } else if (sum > target) {
                    right--;
                } else {
                    left++;
                }
            }
        }
        return result;
    }
}
