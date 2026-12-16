class Solution:
    def countPairs(self, nums: list[int], d: int) -> int:
        def digitSum(num):
            total = 0 
            while num > 0:
                total += num % 10
                num //= 10
            return total

        freq = {}
        count = 0
        for j in range(len(nums)):

            if j >= d:
                s = digitSum(nums[j-d])

                freq[s] = freq.get(s,0) + 1

            curr = digitSum(nums[j])

            count += freq.get(curr,0)
        return count
        
        
            
            
            
        
            
            
                
            
            
        