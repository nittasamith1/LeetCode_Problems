class Solution:
    def firstStableIndex(self, nums: list[int], k: int) -> int:
        res = []
        for i in range(len(nums)):
            if (max(nums[0:i+1]) - min(nums[i:len(nums)])) <= k:
                res.append(i)
        if res == []: return -1
        return min(res)
