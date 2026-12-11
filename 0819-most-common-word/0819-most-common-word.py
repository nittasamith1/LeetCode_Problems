class Solution:
    def mostCommonWord(self, paragraph: str, banned: list[str]) -> str:
        words = paragraph.lower()

        for i in "!?',;.":
            words = words.replace(i," ")

        words = words.split()
        freq = {}

        for i in words:
            if i not in banned:
                freq[i] = freq.get(i,0) + 1
        
        sorted_freq = sorted(freq.items(), key = lambda x : x[1],reverse = True)
        
        k , _ = sorted_freq[0]

        return k

