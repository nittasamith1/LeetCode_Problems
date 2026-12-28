class Solution:
    def twoSum(self, numbers: list[int], target: int) -> list[int]:
        low = 0
        high = len(numbers) - 1

        while low <= high:

            summ = numbers[high] + numbers[low]

            if summ == target:
                return [low+1, high+1]
            
            elif summ < target:
                low += 1

            else:
                high -= 1

        return []

        