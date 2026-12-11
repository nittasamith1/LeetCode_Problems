class Solution {
    public String removeKdigits(String num, int k) {

        int n = num.length();
        char[] stack = new char[n];
        int top = 0;

        for (char c : num.toCharArray()) {

            while (top > 0 && k > 0 && stack[top - 1] > c) {
                top--;
                k--;
            }

            stack[top++] = c;
        }

        top -= k;

        int start = 0;
        while (start < top && stack[start] == '0') {
            start++;
        }

        return start == top ? "0" : new String(stack, start, top - start);
    }
}