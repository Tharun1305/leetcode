class Solution {
    public int longestSubstring(String s, int k) {
        int n=s.length(),ans=0;
        for(int t=1;t<=26;t++){
            int[] a=new int[26];
            int l=0,r=0,u=0,v=0;
            while(r<n){
                int x=s.charAt(r++)-'a';
                if(a[x]++==0) u++;
                if(a[x]==k) v++;
                while(u>t){
                    int y=s.charAt(l++)-'a';
                    if(a[y]--==k) v--;
                    if(a[y]==0) u--;
                }
                if(u==t&&u==v) ans=Math.max(ans,r-l);
            }
        }
        return ans;
    }
}