class Solution {

     private boolean isVowel(char ch) {
        return "aeiou".indexOf(ch) != -1;
    }

    public int maxVowels(String s, int k) {
        int max_ = 0;
        int count=0;
        
        for(int i=0;i<k;i++){
            if(isVowel(s.charAt(i))) count++;
        }

        max_ = count;
        
        for(int i=k;i<s.length();i++){
            if(isVowel(s.charAt(i))) count++;
            if(isVowel(s.charAt(i-k))) count--;
            
            max_=Math.max(max_,count);
        }

        return max_;
    }
}