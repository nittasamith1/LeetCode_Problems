class Solution {
    public String removeDuplicates(String s) {

        Deque<Character> stack = new ArrayDeque<>();

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (!stack.isEmpty() && stack.peek() == ch) {
                stack.pop();
            } else {
                stack.push(ch);
            }
        }

        StringBuilder str = new StringBuilder();

        Iterator<Character> it = stack.descendingIterator();

        while (it.hasNext()) {
            str.append(it.next());
        }

        return str.toString();
    }
}