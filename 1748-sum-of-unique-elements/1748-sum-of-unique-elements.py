class Solution:
    def sumOfUnique(self, nums: list[int]) -> int:
        hashmap = {}
        sum_ = 0
        for i in nums:
            hashmap[i] = hashmap.get(i,0) + 1

        for k,v in hashmap.items():
            if v == 1:
                sum_ += k
        return sum_
            

            

        