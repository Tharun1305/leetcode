class Solution {
    public int largestPalindrome(int n) {
        if(n==1)return 9;
        long max=(long)Math.pow(10,n)-1,min=(long)Math.pow(10,n-1);
        for(long hi=max;hi>=min;--hi){
            long pal=buildPal(hi);
            for(long f=max;f*f>=pal;--f){
                if(pal%f==0)return (int)(pal%1337);
            }
        }
        return -1;
    }
    long buildPal(long hi){
        long res=hi,t=hi;
        while(t>0){res=res*10+t%10;t/=10;}
        return res;
    }
}