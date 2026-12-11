class Solution:
    def generateMatrix(self, n: int) -> list[list[int]]:
        numb = 1
        res=[[0]* n for _ in range(n)]

        top,bottom = 0,n-1
        left, right = 0,n-1

        while top <= bottom and left <= right:

            for i in range(left,right+1):
                res[top][i] = numb
                numb += 1
            top += 1

            for i in range(top,bottom+1):
                res[i][right] = numb
                numb += 1
            right -= 1

            if top <= bottom:
                for i in range(right,left-1,-1):
                    res[bottom][i] = numb
                    numb += 1
                bottom -= 1
            
            if left <= right:
                for i in range(bottom,top-1,-1):
                    res[i][left] = numb
                    numb += 1
                left += 1
        return res



        