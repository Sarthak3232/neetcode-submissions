/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode ans = new ListNode();
        ListNode head = ans;
        ListNode cur1 = list1;
        ListNode cur2 = list2;
        
        while(cur1!= null && cur2!=null){
            System.out.println("in while");
            if(cur1.val <=cur2.val){
                ans.next = new ListNode(cur1.val);
                ans = ans.next;
                cur1 = cur1.next;
            }else{
                ans.next = new ListNode(cur2.val);
                ans = ans.next;

                cur2 = cur2.next;
            }
        }
        while(cur1 !=null){
            ans.next = new ListNode(cur1.val);
            ans = ans.next;

            cur1 = cur1.next;
        }
        while(cur2 !=null){
            ans.next = new ListNode(cur2.val);
            ans = ans.next;

            cur2 = cur2.next;
        }
        

        return head.next;
    }
}