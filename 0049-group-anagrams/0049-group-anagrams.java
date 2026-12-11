class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> temp   = new HashMap<>();

        for(String s:strs){
            char[] arr = s.toCharArray();
            Arrays.sort(arr);
            String sorted = new String(arr);
            
            if(!temp.containsKey(sorted)){
                temp.put(sorted,new ArrayList<>());
            }
            temp.get(sorted).add(s);
        }
        return new ArrayList <>(temp.values());
    }
}