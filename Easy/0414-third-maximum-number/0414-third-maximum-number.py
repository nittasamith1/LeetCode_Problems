class Solution:
    def thirdMax(self, nums: list[int]) -> int:
        nums = set(nums)
        if len(nums)< 3:
            return max(nums)
        nums = sorted(nums,reverse=True)

        return nums[2]


        