class Solution:
    def distinctSubseqII(self, s: str) -> int:
        MOD = 10**9 + 7

        dp = 1
        last = {}

        for c in s:
            new_dp = 2 * dp

            if c in last:
                new_dp -= last[c]

            last[c] = dp
            dp = new_dp % MOD

        return (dp - 1) % MOD