class Solution:
    def countIntersectingIntervals(self, intervals: list[list[int]]) -> int:
        n = len(intervals)
        
        start = sorted(i[0] for i in intervals )
        end = sorted(i[1] for i in intervals )
        j = 0
        non_intersect = 0
        
        for i in range(n):
            while j<n and end[j] < start[i]:
                j += 1
            non_intersect += j
        total = n * (n-1) // 2
        
        return total - non_intersect
                
        