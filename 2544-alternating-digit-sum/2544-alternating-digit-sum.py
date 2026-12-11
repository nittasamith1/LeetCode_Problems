class Solution:
    def alternateDigitSum(self, n: int) -> int:
        string_n = str(n)
        result = 0

        for i in range(len(string_n)):
            if i % 2 == 0:
                result += int(string_n[i])
            else:
                result -= int(string_n[i])
        return result
        