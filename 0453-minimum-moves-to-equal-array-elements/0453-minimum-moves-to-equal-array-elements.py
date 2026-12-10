class Solution:
    def minMoves(self, nums: list[int]) -> int:
        minimum = min(nums)
        result = 0
        for i in nums:
            result += i - minimum
        return result