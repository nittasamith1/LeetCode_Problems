class Solution:
    def frequencySort(self, s: str) -> str:
        hashmap = {}
        result = ""
        for i in s:
            hashmap[i] = hashmap.get(i,0) + 1
        
        sorted_hashmap = sorted(hashmap.items(),key = lambda x : x[1], reverse = True)

        for k,v in sorted_hashmap:
            i = 0
            while i < v:
                result += k
                i += 1
        return result



        