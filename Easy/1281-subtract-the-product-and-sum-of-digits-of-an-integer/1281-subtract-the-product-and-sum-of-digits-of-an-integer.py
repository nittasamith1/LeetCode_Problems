class Solution:
    def subtractProductAndSum(self, n: int) -> int:
        x = n
        prod = 1
        summ = 0

        while x > 0:
            prod *= x % 10
            summ += x % 10
            x //= 10
        return prod - summ

        