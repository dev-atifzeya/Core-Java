package DSA.PratushSir.TwoPointers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Vector;

public class Revision {
    public static void main(String[] args) {
//        int[] a = {2, 7, 11, 15};
//        System.out.println(Arrays.toString(twoSum(a, 9)));

//        int[] b = {1, 1, 2, 3, 3, 5, 6, 9, 9, 9};
//        removeDuplicate(b);

//        int[] c = {2,3,0,9,0,4,0,0,5,0};
//        moveZeros(c);

//        int[] d = {-4, -2, 0, 3, 6};
//        System.out.println(Arrays.toString(squareOfSortedArray(d)));

//        int[] e = {9, 8, 6, 2, 5, 4, 8, 3, 7};
//        containerWater(e);

//        int[] f = {1, 1, -1, 0, -1, 2, -2};
//        threeSum(f);

//        int[] g = {1, 3, -2, 4, 2};
//        System.out.println(fourSumClosest(g, 1));

//        int[] h = {2,2,0,1,0,2,1,0,2};
//        dutchFlag(h);


    }

    public static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void dutchFlag(int[] h) {
        int n = h.length;
        int low = 0;
        int mid = 0;
        int high = n - 1;
        while (mid < high) {
            if (h[mid] == 2) {
                swap(h, mid, high);
                high--;
            } else if (h[mid] == 0) {
                swap(h, mid, low);
                low++;
                mid++;
            } else {
                mid++;
            }
        }
        System.out.println(Arrays.toString(h));
    }

    public static int fourSumClosest(int[] g, int target) {
        Arrays.sort(g);
        int n = g.length;
        int maxSum = Integer.MAX_VALUE;
        for (int i = 0; i < n - 3; i++) {
            for (int j = i + 1; j < n - 2; j++) {
                int left = j + 1;
                int right = n - 1;
                while (left < right) {
                    int sum = g[i] + g[j] + g[left] + g[right];

                    if (sum == target) return sum;
                    if (Math.abs(sum - target) < Math.abs(maxSum - target)) maxSum = sum;
                    if (sum > target) right--;
                    else left++;
                }
            }
        }
        return maxSum;
    }

    public static void threeSum(int[] f) {
        Arrays.sort(f);
        int n = f.length;
        List<List<Integer>> ans = new ArrayList<>();
        for (int i = 0; i < n - 2; i++) {
            if (i > 0 && f[i] == f[i - 1]) continue;
            int left = i + 1, right = n - 1;
            while (left < right) {
                int sum = f[i] + f[left] + f[right];
                if (sum == 0) {
                    List<Integer> res = new ArrayList<>();
                    res.add(f[i]);
                    res.add(f[left]);
                    res.add(f[right]);
                    ans.add(res);
                    left++;
                    right--;
                    while (left < right && f[left] == f[left - 1]) left++;
                    while (left < right && f[right] == f[right + 1]) right--;
                } else if (sum > 0) {
                    right--;
                } else {
                    left++;
                }
            }
        }
        for (List<Integer> triplet : ans) {
            System.out.println(triplet);
        }
    }

    public static void containerWater(int[] e) {
        int n = e.length;
        int left = 0;
        int right = n - 1;
        int maxArea = Integer.MIN_VALUE;
        while (left < right) {
            int width = right - left;
            int height = Math.min(e[left], e[right]);
            int area = width * height;
            maxArea = Math.max(maxArea, area);
            if (e[right] < e[left]) right--;
            else if (e[right] > e[left]) left++;
            else {
                left++;
            }
        }
        System.out.println(maxArea);
    }

    public static int[] twoSum(int[] a, int target) {
        Arrays.sort(a);
        int left = 0, right = a.length - 1;
        while (left < right) {
            int sum = a[left] + a[right];
            if (sum == target) return new int[]{left, right};
            else if (sum < target) left++;
            else right--;
        }
        return new int[]{-1, -1};
    }

    public static void removeDuplicate(int[] b) {
        int n = b.length, i = 0, j = 1, count = 0;
        while (j < n) {
            if (b[j] == b[j - 1]) j++;
            else {
                b[i + 1] = b[j];
                count++;
                i++;
                j++;
            }
        }
        System.out.println(Arrays.toString(b));
        System.out.println("Count of unique ele are : " + count);
    }

    public static void moveZeros(int[] c) {
        int j = 0;
        for (int i = 0; i < c.length; i++) {
            if (c[i] != 0) continue;
            else {
                swap(c, i, j);
            }
        }
        System.out.println(Arrays.toString(c));
    }

    public static int[] squareOfSortedArray(int[] d) {
        int n = d.length;
        int[] ans = new int[n];
        int left = 0, right = n - 1, k = n - 1;
        while (left < right) {
            int squareLeft = d[left] * d[left];
            int squareRight = d[right] * d[right];
            if (squareRight > squareLeft) {
                ans[k] = squareRight;
                right--;
            } else {
                ans[k] = squareLeft;
                left++;
            }
            k--;
        }
        return ans;
    }


}

