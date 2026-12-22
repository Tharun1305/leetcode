class Solution {
    public String removeKdigits(String num, int k) {
        int n=num.length(),top=0;
        if(k==n) return "0";
        char[] st=new char[n];
        for(int i=0;i<n;++i){
            char c=num.charAt(i);
            while(top>0&&k>0&&st[top-1]>c){
                --top;
                --k;
            }
            st[top]=c;
            ++top;
        }
        top-=k;
        int start=0;
        while(start<top&&st[start]=='0') ++start;
        return start==top?"0":new String(st,start,top-start);
    }
}