class Solution:
    def findErrorNums(self, nums: list[int]) -> list[int]:
        n = len(nums)

        expected_sum = n * (n + 1) // 2
        expected_square_sum = n * (n + 1) * (2 * n + 1) // 6

        actual_sum = sum(nums)
        actual_square_sum = sum(x * x for x in nums)

        diff = actual_sum - expected_sum
        square_diff = actual_square_sum - expected_square_sum

        sum_dm = square_diff // diff

        duplicate = (diff + sum_dm) // 2
        missing = sum_dm - duplicate

        return [duplicate, missing]