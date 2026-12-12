class Solution {
    public int[] searchRange(int[] nums, int target) {
        int i=0;
        int j = nums.length-1;
        int[] res = {-1,-1};
        res[0] = firstOcc(nums,target);
        res[1] = LastOcc(nums,target);
        return res;
    }
    public int firstOcc(int[] nums,int t){
        int i=0;
        int j = nums.length-1;
        int ans=-1;
        while(i<=j){
            int mid = i + (j-i) /2;

            if(nums[mid]==t){
                ans = mid;
                j = mid -1;
            }
            else if(nums[mid]>t){
                j = mid -1;
            }
            else{
                i = mid +1;
            }
        }
        return ans;
    }
    public int LastOcc(int[] nums,int t){
        int i=0;
        int j = nums.length-1;
        int ans=-1;
        while(i<=j){
            int mid = i + (j-i) /2;

            if(nums[mid]==t){
                ans = mid;
                i = mid +1;
            }
            else if(nums[mid]>t){
                j = mid -1;
            }
            else{
                i = mid +1;
            }
        }
        return ans;
    }
}