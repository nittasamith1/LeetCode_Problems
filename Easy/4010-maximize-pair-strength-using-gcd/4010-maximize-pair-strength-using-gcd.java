class Solution {
    public int gcd(int a,int b){
        while(b!=0){
           int r = a%b;
            a=b;
            b=r;
        }
        return a;
    }
    public long maxPairStrength(int[] nums) {
    
        long max_ = Long.MIN_VALUE;
    
        for(int i=0;i<nums.length;i++){
            for(int j=i;j<nums.length;j++){
            long g = gcd(nums[i],nums[j]);
            long res = (1L * nums[i]*nums[j]) /  (g * g);
            max_ = Math.max(max_,res);
            }
        }
        return max_;
    } 
}