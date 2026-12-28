class Solution:
    def isPalindrome(self,s,low,high):
        return s[low:high+1] == s[low : high + 1][::-1]

    def validPalindrome(self, s: str) -> bool:
        i = 0
        j = len(s) - 1

        while i < j :
            if s[i] == s[j]:
                i += 1
                j -= 1
            else:
                return self.isPalindrome(s,i,j-1) or self.isPalindrome(s,i+1,j)
                
        return True
        
        