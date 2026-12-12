class Solution:
    def sumDecoded(self, nums: list[int]) -> int:
        sum = 0
        mod = 10 ** 9 + 7
        for i in nums:
            width = i % 10
            d = str(i//10)

            x = int(d[:width])
            y = int(d[width:])

            encoded = pow(x,y,mod)

            sum = (sum + encoded) % mod
        return sum
