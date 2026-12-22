class Solution {
    public int characterReplacement(String s,int k) {
        int[] cnt=new int[26];
        int l=0,max=0;
        for(int r=0;r<s.length();++r){
            int c=s.charAt(r)-'A';
            if(++cnt[c]>max)max=cnt[c];
            if(r-l+1-max>k){--cnt[s.charAt(l)-'A'];++l;}
        }
        return s.length()-l;
    }
}