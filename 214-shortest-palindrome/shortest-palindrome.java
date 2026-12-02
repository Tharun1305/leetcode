class Solution {
    public String shortestPalindrome(String s) {
        int c=kmp(new StringBuilder(s).reverse().toString(),s);
        return new StringBuilder(s.substring(c)).reverse().toString()+s;
    }

    private int kmp(String t,String p) {
        String s=p+'#'+t;
        int[] a=new int[s.length()];
        int i=1,k=0;
        while(i<s.length()) {
            if(s.charAt(i)==s.charAt(k)) {
                a[i++]=++k;
            } else if(k>0) {
                k=a[k-1];
            } else {
                a[i++]=0;
            }
        }
        return a[s.length()-1];
    }
}