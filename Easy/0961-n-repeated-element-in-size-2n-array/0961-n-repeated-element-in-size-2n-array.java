class Solution {
    public int repeatedNTimes(int[] nums) {
        HashMap<Integer,Integer> temp = new HashMap<>();

        for(int i=0;i<nums.length;i++){
            temp.put(nums[i],temp.getOrDefault(nums[i],0)+1);
        }
        int n = nums.length / 2;

       for (Map.Entry<Integer, Integer> entry : temp.entrySet()) {
            if(entry.getValue()==n) return entry.getKey();
        }

        return -1;
    }
}