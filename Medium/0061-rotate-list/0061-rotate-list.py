# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution:
    def rotateRight(self, head: Optional[ListNode], k: int) -> Optional[ListNode]:

        if head is None or head.next is None:
            return head

        slow = head
        fast = head
        curr = head

        length = 0

        while curr:
            curr = curr.next
            length += 1

        k = k % length

        if k==0:
            return head

        for _ in range(k):
            fast = fast.next
        
        while fast.next:
            slow = slow.next
            fast = fast.next

        new_head = slow.next

        slow.next = None

        fast.next = head

        return new_head
            