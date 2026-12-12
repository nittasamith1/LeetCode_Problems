class Solution:
    def missingNumber(self, nums: list[int]) -> int:
        low = 0
        high = len(nums) - 1
        nums.sort()

        while low <= high:

            mid = (low + high) // 2

            if nums[mid] == mid:
                low = mid + 1
            else:
                high = mid - 1
        
        return low
        
        