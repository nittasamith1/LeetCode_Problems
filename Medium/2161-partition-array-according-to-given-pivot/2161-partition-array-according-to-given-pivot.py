class Solution:
    def pivotArray(self, nums: list[int], pivot: int) -> list[int]:
        ans = []

        for i in nums:
            if i < pivot:
                ans.append(i)
        
        for i in nums:
            if i == pivot:
                ans.append(i)
        
        for i in nums:
            if i > pivot:
                ans.append(i)
        
        return ans
        
        