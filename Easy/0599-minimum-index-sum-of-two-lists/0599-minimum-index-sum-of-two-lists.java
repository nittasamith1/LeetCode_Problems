class Solution {
    public String[] findRestaurant(String[] list1, String[] list2) {
        HashMap<String,Integer> map = new HashMap<>();
        ArrayList<String> res = new ArrayList<>();

        for(int i =0;i<list1.length;i++){
            map.put(list1[i],i);
        }
        
        int minSum = Integer.MAX_VALUE;
        for(int i=0;i<list2.length;i++){
            if(map.containsKey(list2[i])){
                int sum = i + map.get(list2[i]);

                if(sum<minSum){
                    minSum = sum;
                    res.clear();
                    res.add(list2[i]);
                }
                else if (sum==minSum){
                    res.add(list2[i]);
                }
            }
        }
        return res.toArray(new String[0]);
    }
}