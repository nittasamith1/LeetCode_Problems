class Solution {
    public List<List<Integer>> findDisappearedNumbers(int[] nums, int lower, int upper) {
        int[] arr = nums.clone();
        List<List<Integer>> res = new ArrayList<>();

        Arrays.sort(arr);

        int numb =  lower;

        for(int n:arr){
            if(n>upper) break;
            if(n<numb) continue;
            if(n>numb) res.add(Arrays.asList(numb,n-1));
            numb = n +1;
        }
        if(numb<=upper) res.add(Arrays.asList(numb,upper));

        return res;
    }
}