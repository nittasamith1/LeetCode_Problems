class Solution:
    def luckyNumbers(self, matrix: list[list[int]]) -> list[int]:
        row_min = [min(row) for row in matrix]
        col_max = [max(col) for col in zip(*matrix)]

        return list(set(row_min) & set(col_max))

            
        

        