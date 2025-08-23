package dsa.interview;
/*
https://leetcode.com/problems/max-consecutive-ones/
 */
public class Leetcode485 {
    public static void main(String[] args) {
        int[] arr = {1,0,0,1,1,0,0,1,1,1,0,1,1,1,1,1};
        //Integer[] arr = {1,0,0,1,1,0,0,1,1,1};
        //Integer[] arr = new Integer[]{1,0,0,1,1,0,0,1,1,1,0,1,1,1,1,1};
        int currentCount =0;
        int maxCount =0;

        for (int i=0;i<arr.length;i++) {
            if (arr[i] == 1) {
               currentCount++;
                maxCount = Math.max(currentCount, maxCount);
            }
            else {
                currentCount =0;
            }
        }
        System.out.println(maxCount);
    }
}
