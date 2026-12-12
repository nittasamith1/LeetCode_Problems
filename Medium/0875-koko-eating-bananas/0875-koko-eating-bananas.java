class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int a = 1;
        int b = Arrays.stream(piles).max().getAsInt();
        int ans = b;

        while (a <= b) {
            int mid = a + (b - a) / 2;

            long hr = 0;

            for (int pile : piles) {
                hr += (long)(pile + mid - 1) / mid;
            }

            if (hr <=h) {
                ans = mid;
                b = mid - 1;
            } else {
                a = mid + 1;
            }
        }

        return ans;
    }
}