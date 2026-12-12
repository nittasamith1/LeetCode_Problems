class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        List<Integer> res = new ArrayList<>();
        HashSet<Integer> set = new HashSet<>();

        int min_=Integer.MAX_VALUE;
        int max_=Integer.MIN_VALUE;

        for(Integer num:nums){
            set.add(num);
            min_ = Math.min(min_,num);
            max_ = Math.max(max_,num);
        }

        for(int i=min_;i<max_;i++){
            if(!set.contains(i)) res.add(i);
        }
        return res;
    }
}