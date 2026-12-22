class Solution {
    public ListNode addTwoNumbers(ListNode l1,ListNode l2) {
        int[] s1=new int[100],s2=new int[100];
        int p1=0,p2=0;
        while(l1!=null){s1[p1++]=l1.val;l1=l1.next;}
        while(l2!=null){s2[p2++]=l2.val;l2=l2.next;}
        ListNode head=null;
        int carry=0;
        while(p1>0||p2>0||carry!=0){
            int sum=carry+(p1>0?s1[--p1]:0)+(p2>0?s2[--p2]:0);
            carry=sum/10;
            ListNode node=new ListNode(sum%10);
            node.next=head;
            head=node;
        }
        return head;
    }
}