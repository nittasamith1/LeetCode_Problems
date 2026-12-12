class Solution {
    List<List<Integer>> res = new ArrayList<>();

    public List<List<Integer>> permute(int[] nums) {
        backtrack(nums,0);
        return res;
    }
    public void backtrack(int[] nums,int ix){
        if(nums.length==ix){
            List<Integer> temp = new ArrayList<>();

            for(Integer n:nums){
                temp.add(n);
            }
            res.add(temp);
            return;
        }

        for(int i=ix;i<nums.length;i++){
            swap(nums,ix,i);

            backtrack(nums,ix+1);

            swap(nums,ix,i);
        }
    }
    public void swap(int[] arr,int index,int i){
        int temp = arr[index];
        arr[index]=arr[i];
        arr[i]= temp;
    }
}