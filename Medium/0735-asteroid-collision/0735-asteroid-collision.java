class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        List<Integer> temp = new ArrayList<>();

        for(int i=0;i<asteroids.length;i++){
            if(asteroids[i]>0){
                temp.add(asteroids[i]);
            }
            else{
                while(!temp.isEmpty() && temp.getLast()>0 && temp.getLast() < Math.abs(asteroids[i]) ){
                    temp.removeLast();
                }
            if(!temp.isEmpty() && temp.getLast() == Math.abs(asteroids[i])){
                temp.removeLast();
            }
            else if(temp.isEmpty() || temp.getLast()<0){
                temp.add(asteroids[i]);
            }
        }
        }
        int[] arr = new int[temp.size()];

        for(int i=0;i<temp.size();i++){
            arr[i] = temp.get(i);
        }
        return arr;
    }
}