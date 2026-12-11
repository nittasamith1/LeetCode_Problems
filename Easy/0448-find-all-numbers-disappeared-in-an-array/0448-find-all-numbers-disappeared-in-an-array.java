class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        List<Integer> temp = new ArrayList<>();
        
        for(int i =1;i<=n;i++){
            if(Arrays.binarySearch(nums, i ) < 0){
                temp.add(i);
            }
        }
        return temp;
    }
}