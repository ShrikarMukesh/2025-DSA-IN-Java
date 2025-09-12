package dsa.leetcode;

public class LeetCode268 {
    public static void main(String[] args) {
        int[] nums = {2,1,0,4,5};
        System.out.println("Missing sum" + missingNumber(nums));
    }

    public static int missingNumber(int[] nums) {
        int n = nums.length;
        int totalSum = n * (n + 1) /2;

        int partialSum = 0;
        for (int i=0;i<n;i++){
            partialSum = partialSum + nums[i];
        }
        return totalSum - partialSum;
    }
}
