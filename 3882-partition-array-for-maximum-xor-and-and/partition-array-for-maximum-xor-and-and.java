class Solution {
    public long maximizeXorAndXor(int[] nums) {
        int n=nums.length,lim=1<<n;
        long ans=0;
        for(int m=0;m<lim;++m) {
            int andB=m==0?0:-1,s=0;
            for(int i=0;i<n;++i) {
                if((m>>i&1)==1) andB&=nums[i];
                else s^=nums[i];
            }
            int mask=~s;
            int[] b=new int[31];
            for(int i=0;i<n;++i) {
                if((m>>i&1)==0) {
                    int x=nums[i]&mask;
                    for(int j=30;j>=0;--j) {
                        if((x>>j&1)==1) {
                            if(b[j]==0) {
                                b[j]=x;
                                break;
                            }
                            x^=b[j];
                        }
                    }
                }
            }
            int best=0;
            for(int j=30;j>=0;--j) {
                if((best^b[j])>best) best^=b[j];
            }
            ans=Math.max(ans,(long)andB+s+2L*best);
        }
        return ans;
    }
}