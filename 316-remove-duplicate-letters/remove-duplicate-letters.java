class Solution {
    public String removeDuplicateLetters(String s) {
        int[] f=new int[26];
        boolean[] v=new boolean[26];
        for(int i=0;i<s.length();++i) ++f[s.charAt(i)-'a'];
        char[] a=new char[26];
        int n=0;
        for(int i=0;i<s.length();++i) {
            int c=s.charAt(i)-'a';
            --f[c];
            if(v[c]) continue;
            while(n>0&&a[n-1]>s.charAt(i)&&f[a[n-1]-'a']>0) v[a[--n]-'a']=false;
            a[n++]=s.charAt(i);
            v[c]=true;
        }
        return new String(a,0,n);
    }
}