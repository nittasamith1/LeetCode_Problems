class Solution {
    public int mySqrt(int x) {
        int i=1;
        int j = x;
        int ans = 0;
        while(i<=j){
            int mid = i + (j-i) / 2;
            long res =(long) mid * mid;
            if(res == x) return mid;
            else if (res < x){
                ans =  mid;
                i = mid +1;
                }
            else j = mid -1;
        }
        return ans;
    }
}