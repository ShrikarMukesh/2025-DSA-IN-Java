package dsa.interview;
/*
https://leetcode.com/problems/move-zeroes/
 */
public class Leetcode283 {
    public static void main(String[] args) {
        int[] arr = {0,9,9,0,1,0,3,13};
        int x = 0;
        for (int i=0;i<arr.length;i++) {
            if(arr[i] != 0){
               arr[x] = arr[i];
               x++;
            }
        }
        for (int i=x;i<arr.length;i++) {
            arr[i] =0;
        }
        System.out.println("After moves");
        for (int j=0;j<arr.length;j++){
            System.out.print(arr[j] + " ");
        }
    }
}
