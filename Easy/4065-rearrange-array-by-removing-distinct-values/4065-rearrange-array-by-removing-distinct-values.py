class Solution:
    def rearrangeArray(self, nums: list[int]) -> list[int]:
        hashmap = {}
        ans = []
        for i in nums:
            hashmap[i] = hashmap.get(i,0) + 1

        while hashmap:
            current = sorted(hashmap.keys())

            for num in current:
                ans.append(num)

                hashmap[num] -= 1

                if hashmap[num] == 0:
                    del hashmap[num]
        return ans
                
            
        