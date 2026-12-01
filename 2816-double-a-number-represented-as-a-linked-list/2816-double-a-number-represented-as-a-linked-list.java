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
    ListNode reverse(ListNode head){
        ListNode temp=head;
        ListNode prev=null;
        while(temp!=null){
            ListNode next=temp.next;
            temp.next=prev;
            prev=temp;
            temp=next;
        }
        return prev;
    }
    public ListNode doubleIt(ListNode head) {
        if(head==null) return head;
        head=reverse(head);
        ListNode temp=head;
        int carry=0;
        while(temp!=null){
            int num=temp.val*2+carry;
            int val=num%10;
            carry=num/10;
            temp.val=val;
            temp=temp.next;
        }
        head=reverse(head);
        if(carry!=0){
            head=new ListNode(carry,head);
        }
        return head;
    }
}