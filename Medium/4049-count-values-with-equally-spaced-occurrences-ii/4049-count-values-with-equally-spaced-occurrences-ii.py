class Solution:
    def countSpecialIntegers(self, nums: list[int]) -> int:
        position = defaultdict(list)

        for i,x in enumerate(nums):
            position[x].append(i)

        count = 0
        dummy = defaultdict(set)

        for x,pos in position.items():
            if len(pos) >= 3:
                i = 1
                while i<len(pos):
                    dummy[x].add(pos[i]-pos[i-1])
                    i+=1
        for x,s in dummy.items():
            if len(s)==1:
                count += 1
        return count