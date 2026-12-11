class Solution:
    def smallerNumbersThanCurrent(self, nums: list[int]) -> list[int]:
        sorted_nums = sorted(nums)

        hashmap = {}
        
        for i in range(len(sorted_nums)):
            if sorted_nums[i] not in hashmap:
                hashmap[sorted_nums[i]] = i
        
        res = []
        for i in nums:
            res.append(hashmap[i])
        return res

        