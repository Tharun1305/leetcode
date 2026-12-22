class Solution {
    public boolean checkInclusion(String s1,String s2) {
        int n1=s1.length(),n2=s2.length();
        if(n1>n2)return false;
        int[] cnt=new int[26];
        for(int i=0;i<n1;++i){++cnt[s1.charAt(i)-'a'];--cnt[s2.charAt(i)-'a'];}
        int diff=0;
        for(int x:cnt)if(x!=0)++diff;
        if(diff==0)return true;
        for(int i=n1;i<n2;++i){
            int in=s2.charAt(i)-'a',out=s2.charAt(i-n1)-'a';
            if(in!=out){
                if(cnt[in]==0)++diff;
                if(--cnt[in]==0)--diff;
                if(cnt[out]==0)++diff;
                if(++cnt[out]==0)--diff;
            }
            if(diff==0)return true;
        }
        return false;
    }
}