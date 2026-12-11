class Solution:
    def minDays(self, n: int) -> int:
        dp = [float('inf')] * (n+1)
        dp[0] = -1

        for i in range(1,n+1):
            k = 1
            while k * (k+1) // 2 <= i:
                points = k * (k+1)//2

                dp[i] = min(dp[i],dp[i-points]+k+1)
                k += 1
        return dp[n]