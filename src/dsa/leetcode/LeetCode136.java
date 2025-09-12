package dsa.leetcode;

import java.util.*;

//https://leetcode.com/problems/single-number/
public class LeetCode136 {
    public static void main(String[] args) {
        int[] nums = {4,1,2,1,2,4,3};
        int result = singleNumber1(nums);
        int result2 = singleNumber2(nums);
        System.out.println(result);
        System.out.println(result2);
    }

    public static int singleNumber2(int[] nums) {
        int xor = 0;
        for(int i=0;i<nums.length;i++){
            xor = xor ^ nums[i];

        }
        return xor;
    }
    public static int singleNumber1(int[] nums) {
        Set<Integer> integerSet = new HashSet<>();
        Map<Integer , Integer> integerIntegerMap = new HashMap<>();
        for (int i=0;i<nums.length;i++){
            boolean flag = integerSet.add(nums[i]);
            if (flag==true) {
                integerIntegerMap.put(nums[i], 1);
            }
            else {
                int counter = integerIntegerMap.get(nums[i]);
                integerIntegerMap.put(nums[i], counter+1);
            }
        }
        System.out.println(integerIntegerMap);
//        for (Map.Entry entry : integerIntegerMap.entrySet()){
//            if (entry.getValue().equals(1)){
//                return (int) entry.getKey();
//            }
//        }
//        return 0;

        //Using java 8
        return integerIntegerMap.entrySet().stream()
                .filter(entry -> entry.getValue().equals(1))
                .map(Map.Entry::getKey)
                .findFirst().orElse(0);
    }
}
