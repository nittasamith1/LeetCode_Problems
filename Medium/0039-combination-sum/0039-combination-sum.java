class Solution {
    List<List<Integer>> ans = new ArrayList<>();

    public List<List<Integer>> combinationSum(int[] candidates, int target) {

        backtrack(candidates,target,0,new ArrayList<>());

        return ans;
        
    }
    public void backtrack(int[] arr,int t,int i,List<Integer> path){

        if(t==0){ 
            ans.add(new ArrayList<>(path));
            return;
        }
        if(i==arr.length || t<0) return;

        path.add(arr[i]);
        backtrack(arr,t-arr[i],i,path);

        path.remove(path.size()-1);

        backtrack(arr,t,i+1,path);
    }
}