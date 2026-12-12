class Solution {
    public double minPrice(int[] prices, int[] discounts) {
        Arrays.sort(prices);
        Arrays.sort(discounts);
        
        double total_amount = 0;
        
        int i = discounts.length-1;
        int j = prices.length-1;
        
        while(i>=0 && j>=0){
                total_amount += prices[j] * (100.0 - discounts[i])/ 100.0  ;
                i--;
                j--; 
            
        }
        while(j>=0){
                total_amount += prices[j];  
                j--;
        }
        return total_amount;
    }
}