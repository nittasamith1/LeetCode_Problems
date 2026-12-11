class Solution {
    public int firstStableIndex(int[] nums, int k) {
        int n = nums.length;

        int[] prefixMax = new int[n];
        int[] sufixMin = new int[n];
        
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for(int i=0;i<n;i++){
            if(max<nums[i]) max = nums[i];
            prefixMax[i] = max;
        }
        for(int i=n-1;i>=0;i--){
            if(min>nums[i]) min = nums[i];
            sufixMin[i] = min;
        }

        for(int i=0;i<n;i++){
            if((prefixMax[i] - sufixMin[i]) <= k){
                return i;
            }
        }
        return -1;
    }
}