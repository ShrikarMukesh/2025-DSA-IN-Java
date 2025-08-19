package dsa.interview;

import java.util.Arrays;

/*
Write a function that reverses a string. The input string is given as an array of characters s.

You must do this by modifying the input array in-place with O(1) extra memory.



Example 1:

Input: s = ["h","e","l","l","o"]
Output: ["o","l","l","e","h"]
Example 2:

Input: s = ["H","a","n","n","a","h"]
Output: ["h","a","n","n","a","H"]
 */
public class Leetcode344 {
    public static void main(String[] args) {
       char[] s = {'h' , 'e'} ;
       reverseString(s);
    }

    public static void reverseString(char[] s) {
        int n = s.length;
        int halfLength = n/2;

        for (int i = 0; i < halfLength; i++) {
            char temp = s[i];
            s[i] = s[n - 1 - i];
            s[n - 1 - i] = temp;
        }

        for (char c : s ){
            System.out.println(c);
        }
    }

}
