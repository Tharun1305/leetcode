class Solution {
    public int strongPasswordChecker(String s) {
        int n=s.length(),a=0,b=0,c=0,rep=0;
        for(char x:s.toCharArray()) {
            if(x>='a'&&x<='z') a=1;
            else if(x>='A'&&x<='Z') b=1;
            else if(x>='0'&&x<='9') c=1;
        }
        int miss=3-a-b-c;
        int[] cnt=new int[3];
        for(int i=0;i<n;) {
            int j=i;
            while(j<n&&s.charAt(i)==s.charAt(j)) ++j;
            int len=j-i;
            if(len>=3) {
                rep+=len/3;
                ++cnt[len%3];
            }
            i=j;
        }
        if(n<6) return Math.max(miss,6-n);
        if(n<=20) return Math.max(miss,rep);
        int del=n-20,ans=del;
        for(int i=0;i<2;++i) {
            int cost=i+1;
            int used=Math.min(cnt[i],del/cost);
            rep-=used;
            del-=used*cost;
        }
        rep-=del/3;
        return ans+Math.max(miss,rep);
    }
}