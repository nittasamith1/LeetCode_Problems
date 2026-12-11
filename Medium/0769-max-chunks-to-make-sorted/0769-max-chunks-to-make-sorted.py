class Solution:
    def maxChunksToSorted(self, arr: list[int]) -> int:
        max_ = 0
        chunks = 0

        for i,n in enumerate(arr):
            max_ = max(max_,n)

            if max_ == i:
                chunks += 1
        return chunks
        