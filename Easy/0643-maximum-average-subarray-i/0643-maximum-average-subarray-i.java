class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int MaxSize = 0;

        for(int i=0;i<k;i++){
            MaxSize += nums[i];
        }

        int size = MaxSize;

        for(int i=k;i<nums.length;i++){
            size += nums[i];
            size -= nums[i-k];
            MaxSize = Math.max(MaxSize,size);
        }
        return (double) MaxSize/k;
    }
}