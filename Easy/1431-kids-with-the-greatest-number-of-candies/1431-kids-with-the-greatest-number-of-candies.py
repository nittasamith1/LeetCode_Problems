class Solution:
    def kidsWithCandies(self, candies: list[int], extraCandies: int) -> list[bool]:
        arr = [False] * len(candies)

        for i in range(len(candies)):
            if candies[i] + extraCandies >= max(candies):
                arr[i] = True
        return arr

        