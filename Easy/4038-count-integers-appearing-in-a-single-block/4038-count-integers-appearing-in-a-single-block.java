class Solution {
    public int countSpecialIntegers(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        Set<Integer> special = new HashSet<>();
        
        for(int i=0;i<nums.length;i++){
            if(seen.contains(nums[i]) && nums[i]!=nums[i-1]){
                special.remove(nums[i]);
            }
            else if(!seen.contains(nums[i])){
                special.add(nums[i]);
                seen.add(nums[i]);
            }
        }
        return special.size();
    }
}