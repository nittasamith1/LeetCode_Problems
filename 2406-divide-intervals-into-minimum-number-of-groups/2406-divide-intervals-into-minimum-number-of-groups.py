class Solution:
    def minGroups(self, intervals: list[list[int]]) -> int:
        arrival, depart = zip(*intervals)
        arrival = list(arrival)
        depart = list(depart)

        arrival.sort()
        depart.sort()

        i = 0
        j = 0
        curr = 0
        max_count = 0

        while i < len(arrival):
            if arrival[i] <= depart[j]:
                curr += 1
                i += 1
                
            else:
                curr -= 1
                j += 1
            max_count = max(max_count, curr)
        
        return max_count