class Solution:
    def countSpecialIntegers(self, nums: list[int]) -> int:
        dummy = defaultdict(list)
        
        for i,x in enumerate(nums):
            dummy[x].append(i)
        count = 0
        for x,pos in dummy.items():
            if len(pos) == 3:
                if pos[1]-pos[0] == pos[2]-pos[1]:
                    count += 1
        return count
            