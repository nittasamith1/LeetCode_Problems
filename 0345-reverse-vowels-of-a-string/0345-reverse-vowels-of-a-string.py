class Solution:
    def reverseVowels(self, s: str) -> str:
        vowels = ['a', 'e', 'i', 'o','u','A','E','I','O','U']
        all_vowels = []
        s = list(s)

        for i in s:
            if i in vowels:
                all_vowels.append(i)

        for i in range(len(s)):
            if s[i] in vowels:
                s[i] = all_vowels.pop()
        return "".join(s)



        