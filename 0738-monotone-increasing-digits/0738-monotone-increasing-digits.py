class Solution:
    def monotoneIncreasingDigits(self, n: int) -> int:
        digits = []
        temp = n

        while temp > 0 :
            last = temp % 10 
            temp //= 10
            digits.append(last)

        for i in range(len(digits)-1):
            if digits[i] < digits[i+1]:
                digits[i] = 9
                digits[i+1] -= 1

                j = i - 1
                while j >=0 :
                    digits[j] = 9
                    j -= 1


        result = 0
        for i in range(len(digits)-1,-1,-1):
            result = result * 10 + digits[i]

        return result



