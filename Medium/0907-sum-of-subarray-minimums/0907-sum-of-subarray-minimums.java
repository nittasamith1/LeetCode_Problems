class Solution {
    public int sumSubarrayMins(int[] arr) {
        int n = arr.length;
        long sum = 0;
        int mod = 1_000_000_007;

        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i <= n; i++) {

            int curr = (i == n) ? Integer.MIN_VALUE : arr[i];

            while (!stack.isEmpty() && arr[stack.peek()] > curr) {

                int mid = stack.pop();

                int left = stack.isEmpty() ? -1 : stack.peek();
                int right = i;

                long count = (long) (mid - left) * (right - mid);

                sum = (sum + count * arr[mid]) % mod;
            }

            if (i < n) {
                stack.push(i);
            }
        }

        return (int) sum;
    }
}