class Solution {
    public String[] findWords(String[] words) {
        int[] row=new int[26];
        String r1="qwertyuiop",r2="asdfghjkl",r3="zxcvbnm";
        for(int i=0;i<r1.length();++i)row[r1.charAt(i)-'a']=1;
        for(int i=0;i<r2.length();++i)row[r2.charAt(i)-'a']=2;
        for(int i=0;i<r3.length();++i)row[r3.charAt(i)-'a']=3;
        String[] tmp=new String[words.length];
        int k=0;
        for(String w:words){
            char c0=w.charAt(0);
            int target=row[c0>='A'&&c0<='Z'?c0-'A':c0-'a'];
            boolean ok=true;
            for(int i=1,n=w.length();i<n;++i){
                char c=w.charAt(i);
                if(row[c>='A'&&c<='Z'?c-'A':c-'a']!=target){ok=false;break;}
            }
            if(ok)tmp[k++]=w;
        }
        return java.util.Arrays.copyOf(tmp,k);
    }
}