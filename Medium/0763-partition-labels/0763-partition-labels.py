class Solution:
    def partitionLabels(self, s: str) -> list[int]:
        last = {ch:i for i, ch in enumerate(s)}

        end = 0
        start = 0

        ans = []

        for i in range(len(s)):
            end = max(end, last[s[i]])

            if i == end:
                ans.append(end - start + 1)
                start = i + 1 
        
        return ans
            
            
            



        