class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        HashMap<Integer,Integer> map = new HashMap<>();

        for(Integer a:arr){
            map.put(a,map.getOrDefault(a,0)+1);
        }
       
       HashSet<Integer> set = new HashSet<>();

       for(int c:map.values()){
        if(!set.add(c)){
            return false;
        }
       }
       return true;
    }
}