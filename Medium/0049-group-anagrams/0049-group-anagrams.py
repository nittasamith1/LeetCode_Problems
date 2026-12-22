class Solution:
    def groupAnagrams(self, strs: list[str]) -> list[list[str]]:
        hashmap = defaultdict(list)

        ans = []

        for i in strs:
            hashmap[tuple(sorted(i))].append(i)
            
        for i in hashmap.values():
            ans.append(i)

        return ans
        