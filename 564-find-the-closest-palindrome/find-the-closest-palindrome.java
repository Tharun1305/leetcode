class Solution {
    public String nearestPalindromic(String n) {
        int len=n.length();
        long num=Long.parseLong(n);
        long[] cand=new long[5];
        cand[0]=(long)Math.pow(10,len-1)-1;
        cand[1]=(long)Math.pow(10,len)+1;
        long prefix=Long.parseLong(n.substring(0,(len+1)/2));
        for(int i=0;i<3;++i){
            long p=prefix+i-1;
            String s=String.valueOf(p);
            String rev=new StringBuilder(s).reverse().toString();
            String pal=s+(len%2==0?rev:rev.substring(1));
            cand[i+2]=Long.parseLong(pal);
        }
        long ans=-1;
        for(long c:cand){
            if(c==num)continue;
            if(ans==-1||Math.abs(c-num)<Math.abs(ans-num)||(Math.abs(c-num)==Math.abs(ans-num)&&c<ans))ans=c;
        }
        return String.valueOf(ans);
    }
}