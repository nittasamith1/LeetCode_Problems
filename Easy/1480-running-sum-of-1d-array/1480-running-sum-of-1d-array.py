class Solution:
    def runningSum(self, nums: list[int]) -> list[int]:
        count = 0
        arr = []
        for i in nums:
            count += i
            arr.append(count)
        return arr


        