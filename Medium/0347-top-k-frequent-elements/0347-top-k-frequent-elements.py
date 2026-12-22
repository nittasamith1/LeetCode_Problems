class Solution:
    def topKFrequent(self, nums: list[int], k: int) -> list[int]:
        hashmap = {}

        for i in nums:
            hashmap[i] = hashmap.get(i,0) + 1
        
        sorted_items = sorted(hashmap.items(),key = lambda x:x[1], reverse = True)

        return [num for num,count in sorted_items[:k]]
        