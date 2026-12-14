class Solution:
    def majorityElement(self, nums: list[int]) -> int:
        freq = {}

        for i in nums:
            freq[i] = freq.get(i,0) + 1

        result = 0
        for k,v in freq.items():
            if result < v :
                key = k
                result = v

        return key
        