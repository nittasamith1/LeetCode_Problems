class Solution:
    def threeSum(self, nums: list[int]) -> list[list[int]]:
        st = set()
        hashmap = set()
        for i in range(len(nums)):
            for j in range(i+1,len(nums)):
    
                if -(nums[i]+nums[j]) in hashmap:
                        temp = [nums[i], nums[j], -(nums[i]+nums[j])]
                        temp.sort()
                        st.add(tuple(temp)) 
                else:
                    hashmap.add(nums[j])
            hashmap.clear()

        return [list(x) for x in st]
                    

        