class Solution:
    def findTheLongestSubstring(self, s: str) -> int:
        mask = 0
        first_seen = {0: -1}
        result = 0

        vowel_bits = {
            'a': 0,
            'e': 1,
            'i': 2,
            'o': 3,
            'u': 4
        }

        for i, ch in enumerate(s):
            if ch in vowel_bits:
                mask ^= (1 << vowel_bits[ch])

            if mask in first_seen:
                result = max(result, i - first_seen[mask])
            else:
                first_seen[mask] = i

        return result