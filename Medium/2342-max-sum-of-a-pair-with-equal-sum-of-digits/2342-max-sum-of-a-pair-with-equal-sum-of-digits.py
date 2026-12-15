class Solution:
    def elementSum(self,numb):
        summ = 0
        while numb > 0:
            summ += numb % 10
            numb //= 10
        return summ

    def maximumSum(self, nums: list[int]) -> int:
        freq = {}

        for i in nums:
            key = self.elementSum(i)

            if key not in freq:
                freq[key] = []

            freq[key].append(i)
        
        prods = []

        for _,v in freq.items():
            if len(v) >= 2:
                v.sort(reverse = True)
                prods.append(v[0] + v[1])
            
        if not prods:
            return -1
        else:
            return max(prods)



        