class Solution {
    public int maxProduct(String[] words) {
        int n=words.length,ans=0;
        int[] m=new int[n],l=new int[n];
        for(int i=0;i<n;++i) {
            l[i]=words[i].length();
            for(int j=0;j<l[i];++j) m[i]|=1<<(words[i].charAt(j)-'a');
        }
        for(int i=0;i<n;++i)
            for(int j=i+1;j<n;++j)
                if((m[i]&m[j])==0) ans=Math.max(ans,l[i]*l[j]);
        return ans;
    }
}