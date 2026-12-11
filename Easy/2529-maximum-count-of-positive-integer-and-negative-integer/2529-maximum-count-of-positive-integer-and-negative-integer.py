class Solution:
    def maximumCount(self, nums: list[int]) -> int:
        n = len(nums)
        left,right = 0,n        

        while left < right :
            mid = (left + right) // 2

            if nums[mid] <= 0:
                left = mid + 1
            else:
                right = mid
        positive_index = n - left

        left,right = 0,n        

        while left < right :
            mid = (left + right) // 2

            if nums[mid] < 0:
                left = mid + 1
            else:
                right = mid
        negative_index = left

        return max(negative_index,positive_index)
    