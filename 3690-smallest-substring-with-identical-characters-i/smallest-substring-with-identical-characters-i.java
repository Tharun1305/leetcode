class Solution {
    public int minLength(String s, int numOps) {
        int n=s.length(),lo=1,hi=n;
        while(lo<hi) {
            int mid=lo+(hi-lo)/2;
            if(can(s,numOps,mid)) hi=mid; else lo=mid+1;
        }
        return lo;
    }
    private boolean can(String s,int numOps,int maxLen) {
        int n=s.length(),ops=0;
        if(maxLen==1) {
            for(int p=0;p<2;++p) {
                int curOps=0;
                for(int i=0;i<n;++i) {
                    char exp=(i%2==0)?(char)('0'+p):(char)('1'-p);
                    if(s.charAt(i)!=exp) ++curOps;
                }
                if(curOps<=numOps) return true;
            }
            return false;
        }
        int run=1;
        for(int i=1;i<n;++i) {
            if(s.charAt(i)==s.charAt(i-1)) {
                ++run;
                if(run>maxLen) { ops+=run/(maxLen+1); run=0; }
            } else {
                if(run>maxLen) ops+=run/(maxLen+1);
                run=1;
            }
        }
        if(run>maxLen) ops+=run/(maxLen+1);
        return ops<=numOps;
    }
}