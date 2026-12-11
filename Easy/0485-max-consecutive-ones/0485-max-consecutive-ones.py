class Solution:
    def findMaxConsecutiveOnes(self, nums: list[int]) -> int:
        count = 0
        res = 0
        for i in nums:
            if i == 1:
                count +=1 
                if res<count:
                    res = count
            else:
                count = 0
        return res
        