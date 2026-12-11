class Solution:
    def separateNumb(self,n):
        res = 0
        while n>0:
            res += (n % 10) ** 2
            n //= 10
        return res

    def isHappy(self, n: int) -> bool:
        seen = set()

        while n != 1:
            if n in seen:
                return False
            seen.add(n)
            n = self.separateNumb(n)
        return True
            



        