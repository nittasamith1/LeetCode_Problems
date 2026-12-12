class Solution {
    public int minimumPushes(String word) {
        int[] wFre = new int[26];

        for(char c:word.toCharArray()){
            wFre[c-'a']++;
        }

        Arrays.sort(wFre);

        int count=0;
        int j=0;

        for(int i=25;i>=0;i--){
            if(wFre[i]==0) continue;
            count += ((j / 8) + 1) * wFre[i];
            j++;
        }
        return count;
    }
}