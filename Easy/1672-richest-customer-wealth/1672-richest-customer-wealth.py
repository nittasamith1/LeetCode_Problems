class Solution:
    def maximumWealth(self, accounts: list[list[int]]) -> int:
        res = 0
        for i in range(len(accounts)):
            dummy = 0
            for j in range(len(accounts[i])):
                dummy += accounts[i][j]
            res = max(res,dummy)
        return res
                
        