class Solution:
    def rearrangeArray(self, nums: list[int]) -> list[int]:
        neg = []
        pos = []
        result  = []

        for i in nums:
            if i < 0:
                neg.append(i)
            else:
                pos.append(i)
        
        for i in range(len(nums)):
            if i% 2 == 0:
                result.append(pos[i//2])
            else:
                result.append(neg[i//2])
                
        return result
        
        