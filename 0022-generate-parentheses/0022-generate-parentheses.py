class Solution:
    def generateParenthesis(self, n: int) -> list[str]:
        result = []

        def backtrack(current,open_paren,closed_paren):
            if len(current) == 2 * n:
                result.append(current)
                return
            if open_paren < n:
                backtrack(current + "(",open_paren + 1,closed_paren)
            if open_paren > closed_paren:
                backtrack(current + ")",open_paren,closed_paren+1)
                
        backtrack("",0,0)    
        return result



        