class Solution:
    def moveZeroes(self, nums: list[int]) -> None:
        j = 0
        
        for i in range(len(nums)):
            if nums[i] != 0 :
                temp = nums[j]
                nums[j] = nums[i]
                nums[i] = temp
                j+=1
        

        