class Solution:
    def decompressRLElist(self, nums: list[int]) -> list[int]:
        ans = []

        i = 0
        j = 1

        while i < j and j < len(nums):
            for _ in range(nums[i]):
                ans.append(nums[j])
            i += 2
            j += 2
        
        return ans


        