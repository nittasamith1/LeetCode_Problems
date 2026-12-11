class Solution:
    def findAnagrams(self, s: str, p: str) -> list[int]:
        if len(p) > len(s):
            return []

        p_count = [0] * 26
        window_count = [0] * 26

        for ch in p:
            p_count[ord(ch) - ord('a')] += 1

        res = []
        k = len(p)

        for i in range(len(s)):
            window_count[ord(s[i]) - ord('a')] += 1

            if i >= k:
                window_count[ord(s[i - k]) - ord('a')] -= 1

            if window_count == p_count:
                res.append(i - k + 1)

        return res