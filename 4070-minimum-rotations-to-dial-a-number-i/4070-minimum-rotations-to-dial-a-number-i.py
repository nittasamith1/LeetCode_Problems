class Solution:
    def minRotations(self, s: str) -> int:
        curr = 0
        rotations =0

        for ch in s:
            target = int(ch)

            diff = abs (target - curr)

            rotations += min(diff, 10 - diff)

            curr = target
        return rotations
        