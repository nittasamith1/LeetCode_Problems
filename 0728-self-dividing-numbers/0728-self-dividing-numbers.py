class Solution:
     def selfDividingNumbers(self, left: int, right: int) -> list[int]:
        res = []
       
        for i in range(left,right+1):
            x = i
            isValid = True

            while x > 0:
                digit = x % 10
    
                if digit == 0 or i % digit != 0:
                    isValid = False
                    break
                x //=10
                
            if isValid:
                res.append(i)
            
        return res
            



        


        