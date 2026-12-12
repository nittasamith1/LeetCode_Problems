class Solution {
    public int numberOfSubstrings(String s) {

        int c = 0;
        int a =0;
        int[] sFre = new int[3];

        for(int i=0;i<s.length();i++){

            sFre[s.charAt(i)-'a']++;

            while(sFre[0]>0 && sFre[1]>0 && sFre[2]>0){
                c += s.length()-i;
                sFre[s.charAt(a)-'a']--;
                a++;
            }
        }
        return c;
    }
}