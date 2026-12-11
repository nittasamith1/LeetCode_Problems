# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution:
    def splitListToParts(self, head: Optional[ListNode], k: int) -> List[Optional[ListNode]]:
        res = []
        curr = head
        length = 0

        while curr:
            curr = curr.next
            length += 1
        
        base = length // k
        remain = length % k

        curr = head

        for i in range(k):

            size = base

            if i < remain:
                size += 1

            if size == 0:
                res.append(None)
                continue
            
            part_head = curr
            
            for _ in range(size - 1):
                curr = curr.next
            
            next_part = curr.next

            curr.next = None

            res.append(part_head)

            curr = next_part

        return res



