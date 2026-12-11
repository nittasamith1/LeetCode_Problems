class Solution:
    def findDuplicates(self, nums: list[int]) -> list[int]:
        hashmap = {}
        res = []
        for i in nums:
            hashmap[i] = hashmap.get(i,0) + 1
        
        for k,v in hashmap.items():
            if v == 2:
                res.append(k)
        return res

        