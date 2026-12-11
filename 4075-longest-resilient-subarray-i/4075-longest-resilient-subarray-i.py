class Solution:
    def resilientSubarray(self, nums: list[int], k: int) -> int:
        n = len(nums)
        ans = 1
        left = 0

        for right in range(n):
            if right > 0 and nums[right] % k != nums[right-1] % k:
                left = right

            length = right -left +1
            remainder = nums[right] % k

            if length == 1 or (length - 1) * remainder % k == 0 :
                ans = max(ans,length)
        return ans
                    
            
        