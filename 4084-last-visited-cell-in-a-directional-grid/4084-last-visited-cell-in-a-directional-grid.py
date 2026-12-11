class Solution:
    def lastVisitedCell(self, grid: list[list[str]]) -> list[int]:
        seen = {(0,0)}
        m = len(grid)
        n = len(grid[0])

        directions = {
            'L' : (0,-1),
            'R' : (0,1),
            'U' : (-1,0),
            'D' : (1,0)
        }

        i = 0
        j = 0
        while True:
            di,dj = directions[grid[i][j]]

            ni,nj = i + di , j + dj

            if not (0<=ni<m and 0<=nj<n):
                return [i,j]

            if (ni,nj) in seen:
                return [i,j]

            i,j = ni,nj

            seen.add((i,j))
            