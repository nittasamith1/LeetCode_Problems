class Solution:
    def smallestRepunitDivByK(self, k: int) -> int:
        res = 0

        for i in range(1,k+1):
            res = (res * 10 + 1) % k

            if res == 0 :
                return i 
                
        return -1
