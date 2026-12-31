class Solution:
    def numOfUnplacedFruits(self, fruits: List[int], baskets: List[int]) -> int:
    
        n = len(fruits)
        ans = 0

        for i in range(n):
            j = 0
            while j < len(baskets):
                if fruits[i] <= baskets[j]:
                    baskets.pop(j)
                    break
                else:
                    j += 1
            
            else:
                ans += 1
        return ans


        