class Solution {
    public int maximumLengthSubstring(String s) {

        int[] freq = new int[26];
        int left =0;
        int res = 0;

        for(int right=0;right<s.length();right++){
            char ch = s.charAt(right);

            freq[ch-'a']++;

            while(freq[ch-'a']>2){

                char leftchar = s.charAt(left);
                freq[leftchar-'a']--;
                left++;
            }
            res = Math.max(res,right-left+1);
        }
        return res;
    }
}