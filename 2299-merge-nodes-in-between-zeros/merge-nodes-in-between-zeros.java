class Solution {
    public ListNode mergeNodes(ListNode head) {
        ListNode ans=head.next,curr=ans;
        while(curr!=null) {
            int sum=0;
            while(curr.val!=0) { sum+=curr.val; curr=curr.next; }
            ans.val=sum;
            curr=curr.next;
            ans.next=(curr!=null)?curr:null;
            ans=ans.next;
        }
        return head.next;
    }
}