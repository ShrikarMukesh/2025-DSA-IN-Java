package dsa.interview;

public class Leetcode121 {
    public static void main(String[] args) {
        int[] prices = {7,1,5,3,6,4};
        int buy = prices[0];
        int maxProfit = 0;
        for(int i=1;i<prices.length;i++) {
          if(prices[i] - buy > maxProfit) {
              maxProfit = prices[i] - buy;
          }
          if (prices[i] < buy) {
              buy = prices[i];
          }
        }
        System.out.println(maxProfit);
    }
}
