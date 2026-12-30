# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution:
    def partition(self, head: ListNode | None, x: int) -> ListNode | None:
        smaller = ListNode(0)
        larger = ListNode(0)

        s = smaller
        l = larger

        while head:
            if head.val < x:
                s.next = head
                s = s.next
            else:
                l.next = head
                l = l.next
            head = head.next

        l.next = None
        s.next = larger.next

        return smaller.next
            

        