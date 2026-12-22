class Solution {
    ListNode h;
    Random r=new Random();

    public Solution(ListNode head) {
        h=head;
    }

    public int getRandom() {
        int ans=0,i=1;
        for(ListNode p=h;p!=null;p=p.next,++i)
            if(r.nextInt(i)==0) ans=p.val;
        return ans;
    }
}