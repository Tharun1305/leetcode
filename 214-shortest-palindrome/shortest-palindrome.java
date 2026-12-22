class Solution {
    public String shortestPalindrome(String s) {
        String t=s+"#"+new StringBuilder(s).reverse();
        int[] l=new int[t.length()];
        for(int i=1,j=0;i<t.length();++i){
            while(j>0&&t.charAt(i)!=t.charAt(j)) j=l[j-1];
            if(t.charAt(i)==t.charAt(j)) ++j;
            l[i]=j;
        }
        return new StringBuilder(s.substring(l[t.length()-1])).reverse()+s;
    }
}