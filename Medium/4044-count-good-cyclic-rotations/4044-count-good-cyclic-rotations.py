class Solution:
    def countGoodRotations(self, nums: list[int]) -> int:
        n = len(nums)
        count = 0
        half = n//2
        
        if half == 0:
            return 0

        total = sum(nums)

        window = sum(nums[:half])

        for i in range(n):
            if window > total - window:
                count += 1

            window -= nums[i]
            window += nums[(i+half)%n]
            
        return count
            