class Solution {
    public boolean checkDivisibility(int n) {
        int temp = n;
        int prod = 1;
        int sum = 0;

        while(temp>0){
            int last = temp%10;
            temp /= 10;
            sum += last;
            prod *= last;
        }
        if(n % (sum+prod)==0) return true;
        return false;
    }
}