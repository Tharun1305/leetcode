class Solution {
    public ListNode reverseKGroup(ListNode h, int k) {
        if(h==null) return null;

        ListNode t=h;
        for(int i=0;i<k;++i) {
            if(t==null) return h;
            t=t.next;
        }

        ListNode nh=reverse(h,t);
        h.next=reverseKGroup(t,k);

        return nh;
    }

    private ListNode reverse(ListNode c,ListNode e) {
        ListNode p=null;

        while(c!=e) {
            ListNode n=c.next;
            c.next=p;
            p=c;
            c=n;
        }

        return p;
    }
}