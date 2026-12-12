class Solution {
    public int subarraySum(int[] nums, int k) {
     int ans =0;
     HashMap<Integer,Integer> map = new HashMap<>();
     int prefix=0;
     map.put(0,1);

     for(Integer num:nums){
        prefix += num;

        if(map.containsKey(prefix-k)){
            ans += map.get(prefix-k);
        }
        map.put(prefix,map.getOrDefault(prefix,0)+1);
     }
     return ans;
    }
}