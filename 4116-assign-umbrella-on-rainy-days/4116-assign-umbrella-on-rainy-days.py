class Solution:
    def assignUmbrella(self, rain: list[int]) -> list[str]:
        result = []
        alice = 0
        bob = 0

        for i in range(len(rain)):
            if rain[i] == 0:
                result.append("None")
                
            elif i < len(rain)- 1 and rain[i+1] == 1:

                if alice <= bob :
                    result.append("Alice")
                    alice += 1
                else:
                    result.append("Bob")
                    bob += 1
            else:
                result.append("Bob")
                bob += 1
                
        return result
        