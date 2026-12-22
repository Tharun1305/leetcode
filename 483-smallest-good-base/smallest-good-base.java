class Solution {
    public String smallestGoodBase(String n) {
        long val=Long.parseLong(n);
        int maxM=63-Long.numberOfLeadingZeros(val);
        for(int m=maxM;m>=2;--m){
            long k=(long)Math.pow(val,1.0/m);
            if(k<2)continue;
            long sum=1,cur=1;
            for(int i=0;i<m;++i){
                cur*=k;
                sum+=cur;
            }
            if(sum==val)return Long.toString(k);
        }
        return Long.toString(val-1);
    }
}