class Solution:
    def countRotations(self, s: str, k: int) -> int:
        res = 0
        
        for i in range(len(s)):
            rotated = s[i:] + s[:i]
            
            score = 0
            for j in range(len(rotated)-1):
                if rotated[j]==rotated[j+1]:
                    score += 1
                    
            if score == k:
                res += 1
        return res