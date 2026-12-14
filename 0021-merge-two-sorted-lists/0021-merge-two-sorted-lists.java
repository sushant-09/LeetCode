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
        ListNode node1=list1, node2=list2;
        ListNode dummy=new ListNode();
        ListNode curr=dummy;
        while(node1 != null && node2 != null){
            if(node1.val<node2.val){
                curr.next=node1;
                node1=node1.next;
            } else{
                curr.next=node2;
                node2=node2.next;
            }
            curr=curr.next;
        }
        if(node1!=null){
            curr.next=node1;
        }
        if(node2!=null){
            curr.next=node2;
        }
        return dummy.next;
    }
}