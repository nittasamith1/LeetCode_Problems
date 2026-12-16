class Solution:
    def maxProfit(self, prices: list[int]) -> int:
        min_price = math.inf
        max_profit = 0
        
        for i in prices:
            if i < min_price:
                min_price = i
            else:
                max_profit = max(max_profit,i - min_price)

        return max_profit
            
        