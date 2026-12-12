class Solution {
    List<List<Integer>> res = new ArrayList<>();

    public List<List<Integer>> permuteUnique(int[] nums) {
        backtrack(nums,0);
        return res;
    }
    public void backtrack(int[] nums,int index){
        if(nums.length==index){
            List<Integer> temp = new ArrayList<>();

            for(Integer n:nums){
                temp.add(n);
            }
            res.add(temp);
            return;
        }
        HashSet<Integer> used = new HashSet<>();

        for(int i=index;i<nums.length;i++){

            if(used.contains(nums[i])){
                continue;
            }
            used.add(nums[i]);

            swap(nums,index,i);
            backtrack(nums,index+1);
            swap(nums,index,i);
        }
    }
    public void swap(int[] arr,int index,int i){
        int temp = arr[index];
        arr[index]=arr[i];
        arr[i]=temp;
    }
}