class Solution {
    public int superPow(int a,int[] b) {
        int r=1;
        a%=1337;
        for(int x:b) r=pow(r,10)*pow(a,x)%1337;
        return r;
    }
    int pow(int a,int b) {
        int r=1;
        while(b>0) {
            if((b&1)==1) r=r*a%1337;
            a=a*a%1337;
            b>>=1;
        }
        return r;
    }
}