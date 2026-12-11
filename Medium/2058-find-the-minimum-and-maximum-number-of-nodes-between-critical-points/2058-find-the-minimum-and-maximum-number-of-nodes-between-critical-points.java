class Solution {
    public int[] nodesBetweenCriticalPoints(ListNode head) {

        int[] res = {-1, -1};

        if (head == null || head.next == null || head.next.next == null) {
            return res;
        }

        ListNode prev = head;
        ListNode curr = head.next;

        int pos = 1;

        int first = -1;
        int last = -1;
        int minDist = Integer.MAX_VALUE;

        while (curr.next != null) {

            ListNode next = curr.next;
            pos++;

            if ((curr.val > prev.val && curr.val > next.val) ||
                (curr.val < prev.val && curr.val < next.val)) {

                if (first == -1) {
                    first = pos;
                } else {
                    minDist = Math.min(minDist, pos - last);
                }

                last = pos;
            }

            prev = curr;
            curr = next;
        }

        if (first == last) {
            return res;
        }

        res[0] = minDist;
        res[1] = last - first;

        return res;
    }
}