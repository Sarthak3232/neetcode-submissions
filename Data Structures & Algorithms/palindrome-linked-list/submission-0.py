# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution:
    def isPalindrome(self, head: Optional[ListNode]) -> bool:
        #find mid
        slow = head
        fast = head
        while fast and fast.next:
            slow = slow.next;
            fast = fast.next.next

        middle = slow
        #reverse
        prev = None
        curr = middle;
        while(curr !=None):
            nextNode = curr.next
            curr.next = prev
            prev = curr
            curr = nextNode
        curr = prev


        #compare from head and from curr
        start = head
        while curr and start:
            if (curr.val != start.val):
                return False
            start = start.next
            curr = curr.next 
      

        return True



        
        #find middle
        #reverse second half and keep beggining pointer
        #compare each

