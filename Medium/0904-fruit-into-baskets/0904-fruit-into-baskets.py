class Solution:
    def totalFruit(self, fruits: list[int]) -> int:

        fruits_counts = defaultdict(int)
        start = 0
        max_fruits = 0

        for end in range(len(fruits)):
            fruits_counts[fruits[end]] += 1

            while len(fruits_counts) > 2:
                fruits_counts[fruits[start]] -= 1

                if fruits_counts[fruits[start]] == 0:
                    del fruits_counts[fruits[start]]
                
                start += 1

            max_fruits = max(max_fruits, end - start + 1)
        
        return max_fruits



        