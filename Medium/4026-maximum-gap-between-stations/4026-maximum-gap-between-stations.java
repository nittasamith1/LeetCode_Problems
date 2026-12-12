class Solution {
    public int maximumGap(String skill, String station) {
        int[] left = new int[skill.length()];
        int j =0;
        for(int i=0;i<skill.length();i++){
            while(station.charAt(j)!=skill.charAt(i)){
               j++;
            }
            left[i]=j;
            j++;
        }

        int[] right = new int[skill.length()];

        j = station.length()-1;

        for(int i = skill.length()-1;i>=0;i--){
            while(station.charAt(j)!=skill.charAt(i)){
                j--;
            }
            right[i]=j;
            j--;
        }
            
        int max = 0;
        for(int i=0;i<skill.length()-1;i++){
            max = Math.max(max,right[i+1]-left[i]);
        }
        return max;
    }
}