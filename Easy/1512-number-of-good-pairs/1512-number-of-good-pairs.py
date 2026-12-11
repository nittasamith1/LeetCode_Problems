class Solution:
    def numIdenticalPairs(self, nums: list[int]) -> int:
        count = 0
        freq = {}
 
        for i in nums:
            if i in freq:
                count += freq[i]
            freq[i] = freq.get(i,0) + 1
           
        return count
            
        