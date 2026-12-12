class Solution {
    public List<List<Integer>> generate(int numRows) {

        List<List<Integer>> temp = new ArrayList<>();

        for (int i=0;i<numRows;i++){
            temp.add(new ArrayList<>());
            for(int j=0;j<=i;j++){
                if(j==0 || j==i){
                    temp.get(i).add(1);
                }
                else{
                temp.get(i).add(temp.get(i-1).get(j-1)+temp.get(i-1).get(j));
                }
            }
        }
        return temp;
    }
}