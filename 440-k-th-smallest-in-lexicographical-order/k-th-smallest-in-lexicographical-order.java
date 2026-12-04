
class Solution {
    public int findKthNumber(int n,int k) {
        int prefix=1;
        for(int count=1;count<k;) {
            int curr=getCountWithPrefix(prefix,prefix+1,n);
            if(count+curr<=k) {
                count+=curr;
                ++prefix;
            } else {
                prefix*=10;
                ++count;
            }
        }
        return prefix;
    }

    private int getCountWithPrefix(long start,long end,int n) {
        int count=0;
        while(start<=n) {
            count+=Math.min(n+1,end)-start;
            start*=10;
            end*=10;
        }
        return count;
    }
}
