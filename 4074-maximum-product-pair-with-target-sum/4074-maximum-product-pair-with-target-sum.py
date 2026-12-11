class Solution:
    def maxProductPair(self, nums: list[int], target: int) -> list[int]:
        result = [-1,-1]
        max_product = float("-inf")
        n = len(nums)
        
        for i in range(n):
            for j in range(n):
                if i != j and nums[i] + nums[j] == target and nums[i] > nums[j]:
                    product = nums[i] * nums[j]
                    
                    if product > max_product:
                        max_product = product
                        result = [i, j]
        return result
            
            
        