class Solution:
    def getFactorCount(self, n):
        count = 0
        summ = 0

        for i in range(1, int(n ** 0.5) + 1):
            if n % i == 0:
                count += 1
                summ += i

                if i != n // i:
                    count += 1
                    summ += n // i

        return count, summ

    def sumFourDivisors(self, nums: list[int]) -> int:
        total = 0

        for i in nums:
            count, summ = self.getFactorCount(i)

            if count == 4:
                total += summ

        return total