class Solution:
    def maxEqualAdjacentPairs(self, nums: list[int]) -> int:
        base = 0

        pairs = defaultdict(int)

        for a,b in zip(nums,nums[1:]):
            if a == b:
                base += 1
            else:
                if a > b:
                    a,b = b,a
                pairs[(a,b)] += 1

        return base + (max(pairs.values()) if pairs else 0)

        
        