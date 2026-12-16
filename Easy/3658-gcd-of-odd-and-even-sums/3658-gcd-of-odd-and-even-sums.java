class Solution {
    public int gcdOfOddEvenSums(int n) {
        int sumOdd = n * n;
        int sumEven = n * (n+1);
        int reminder=-1;
        int a = sumOdd;
        int b = sumEven;
        while(reminder!=0){
            reminder = a % b;
            a = b;
            b= reminder;
        }
        return a;
    }
}