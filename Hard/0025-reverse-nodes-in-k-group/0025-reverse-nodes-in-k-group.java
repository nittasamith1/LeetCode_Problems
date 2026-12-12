/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) {
 *         this.val = val;
 *         this.next = next;
 *     }
 * }
 */

class Solution {

    public ListNode findKthNode(ListNode head, int k) {
        k--;

        while (head != null && k > 0) {
            head = head.next;
            k--;
        }

        return head;
    }

    public ListNode reverseKGroup(ListNode head, int k) {

        ListNode curr = head;
        ListNode prevLast = null;

        while (curr != null) {

            ListNode kthNode = findKthNode(curr, k);

            if (kthNode == null) {
                if (prevLast != null) {
                    prevLast.next = curr;
                }
                break;
            }

            ListNode nextNode = kthNode.next;

            kthNode.next = null;

            ListNode newHead = reverse(curr);

            if (curr == head) {
                head = newHead;
            } else {
                prevLast.next = newHead;
            }

            prevLast = curr;

            curr = nextNode;
        }

        return head;
    }

    public ListNode reverse(ListNode head) {

        ListNode prev = null;
        ListNode curr = head;

        while (curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        return prev;
    }
}