class Solution {

    static List<Integer> digits(int n) {
        List<Integer> temp = new ArrayList<>();

        if (n == 0) {
            temp.add(0);
            return temp;
        }

        while (n != 0) {
            int last = n % 10;
            temp.add(last);
            n /= 10;
        }

        return temp;
    }

    public int smallestNumber(int n, int t) {
        List<Integer> temp = digits(n);

        int prod = 1;

        for (Integer i : temp) {
            prod *= i;
        }

        if (prod % t == 0) {
            return n;
        }
        return smallestNumber(n+1,t);
    }
}