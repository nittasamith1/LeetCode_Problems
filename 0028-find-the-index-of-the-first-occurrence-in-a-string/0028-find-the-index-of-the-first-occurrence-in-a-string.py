class Solution:
    def strStr(self, haystack: str, needle: str) -> int:

        if needle not in haystack :
            return -1
        
        i = 0
        j = 0
        start = 0

        while i < len(haystack) and j < len(needle):
            if haystack[i] == needle[j] :
                i += 1
                j += 1

                if j == len(needle):
                    return start
            else:
                start += 1
                i = start
                j = 0

        return -1
        