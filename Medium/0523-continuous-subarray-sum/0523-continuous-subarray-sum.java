class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        int[] prefix = new int[nums.length];
        HashMap<Integer,Integer> temp = new HashMap<>();

        prefix[0] = nums[0];
        temp.put(0,-1);

        for(int i=1;i<nums.length;i++){
            prefix[i]=nums[i]+prefix[i-1];
        }

        for(int i=0;i<nums.length;i++){
            int r = prefix[i]%k;

            if(!temp.containsKey(r)){
                temp.put(r,i);
            }
            int previousIndex = temp.get(r);
            if((i-previousIndex) > 1) return true;
        }
        return false;
    }
}