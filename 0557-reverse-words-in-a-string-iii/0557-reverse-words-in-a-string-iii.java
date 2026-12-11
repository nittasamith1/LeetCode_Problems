class Solution {
    public String reverseWords(String s) {
       String[] str = s.split(" ");

       StringBuilder sb = new StringBuilder();

       for(String w:str){
           sb.append(new StringBuilder(w).reverse());
           sb.append(" ");
       }
       return sb.toString().trim();
    }
}