class Solution {
    public int maxProfit(int[] prices) {
        int MinPrice = Integer.MAX_VALUE;
        int Max_Profit=0; 

        for(int i=0;i<prices.length;i++){
             if(prices[i]<MinPrice){
                MinPrice = prices[i];
             }
             else{
                Max_Profit = Math.max(Max_Profit, prices[i] - MinPrice);
             }
        }

       return Max_Profit; 
    }
}