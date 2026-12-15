class Solution:
    def findDiagonalOrder(self, mat: list[list[int]]) -> list[int]:
        hashmap = {}
        result = []
        for i in range(len(mat)):
            for j in range(len(mat[0])):
                if i + j not in hashmap:
                    hashmap[i + j] = []
                hashmap[i+j].append(mat[i][j])

        for k,v in hashmap.items():
            if k % 2 == 0:
                v.reverse()
                result.extend(v)
            else:
                result.extend(v)
        return result
        
        