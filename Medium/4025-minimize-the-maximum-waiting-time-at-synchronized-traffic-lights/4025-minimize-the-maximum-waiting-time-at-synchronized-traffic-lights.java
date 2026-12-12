class Solution {
    public int minPenalty(int period, int[] lights, int[] arrivalTime) {
        int ans = 0;
        int maxLight =0;
        
        for(Integer i:lights){
            maxLight = Math.max(maxLight,i);
        }
        
        for(Integer a:arrivalTime){
            int r = a % period;
            
            if(r>=maxLight){
                ans = Math.max(ans,period-r);
            }
        }
        return ans;
    }
}