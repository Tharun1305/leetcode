class Solution {
    public int numDecodings(String s) {
        int n=s.length(),a=1,b=0;
        for(int i=n-1;i>=0;--i) {
            int c=s.charAt(i)=='0'?0:a;
            if(i<n-1&&s.charAt(i)=='1'||i<n-1&&s.charAt(i)=='2'&&s.charAt(i+1)<='6') c+=b;
            b=a;
            a=c;
        }
        return a;
    }
}