class Solution {
    public int findGCD(int[] nums) {
        int min_ = Integer.MAX_VALUE;
        int max_ = Integer.MIN_VALUE;

        for(int i =0;i<nums.length;i++){
            if(max_<nums[i]) max_ = nums[i];
            if(min_>nums[i]) min_ = nums[i];
        }

        while(max_!=0){
            int r = min_ % max_;
            min_ = max_;
            max_ = r;
        }

        return min_;
    }
}