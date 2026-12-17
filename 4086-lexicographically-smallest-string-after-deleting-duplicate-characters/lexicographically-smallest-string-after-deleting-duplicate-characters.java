class Solution {
    public String lexSmallestAfterDeletion(String s) {
        int n=s.length();
        int[] cnt=new int[26];
        for(int i=0;i<n;++i) ++cnt[s.charAt(i)-'a'];
        char[] stk=new char[n];
        int top=0;
        for(int i=0;i<n;++i) {
            char c=s.charAt(i);
            while(top>0&&stk[top-1]>c&&cnt[stk[top-1]-'a']>1) { --cnt[stk[--top]-'a']; }
            stk[top++]=c;
        }
        while(top>0&&cnt[stk[top-1]-'a']>1) --cnt[stk[--top]-'a'];
        return new String(stk,0,top);
    }
}