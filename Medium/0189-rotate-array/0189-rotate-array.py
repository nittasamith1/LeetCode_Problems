class Solution:
    def rotate(self, nums: list[int], k: int) -> None:
        """
        Do not return anything, modify nums in-place instead.
        """
        k %= len(nums)

        numb = len(nums) - k
        list1 = []
        list2 = []

        for i in range(numb):
            list1.append(nums[i])

        for i in range(numb,len(nums)):
            list2.append(nums[i])

        list1.reverse()
        list2.reverse()

        result = list1 + list2

        result.reverse()

        nums[:] = result



        