class Solution {
    public boolean isPalindrome(String s){

        return s.equals(new StringBuilder(s).reverse().toString());
    }
    public boolean isPalindromic(String s) {
        String str = "";

        for(char ch:s.toCharArray()){
            int ascii = (int) ch;

            String binary = String.format("%8s",Integer.toBinaryString(ascii)).replace(' ','0');

            str += binary;
        }
        return isPalindrome(str);
    }
}