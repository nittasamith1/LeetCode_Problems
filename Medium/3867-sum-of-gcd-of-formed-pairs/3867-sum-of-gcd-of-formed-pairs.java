class Solution {
    int GCD(int a,int b){
        int remainder =-1;
        while(remainder!=0){
            remainder = a % b;
            a = b;
            b = remainder;
        }
        return a;
    }
    public long gcdSum(int[] nums) {
        int mxi=0;
        int[] prefixGCD = new int[nums.length];
        for(int i=0;i<nums.length;i++){
            if(nums[i]>mxi){
                mxi = nums[i];
            }
            prefixGCD[i] = GCD(nums[i],mxi);
        }
        Arrays.sort(prefixGCD);
        
        int max_= 0;
        int min_ = Integer.MAX_VALUE;
        
        int i = 0;
        int j = prefixGCD.length-1;
        long sum_ = 0;
        while(i<j){
            
            sum_ += GCD(prefixGCD[i],prefixGCD[j]);

            i++;
            j--;
        }
    return sum_;
    }
}