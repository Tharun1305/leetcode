class Solution {
    public int maxProduct(String[] words) {
        int n=words.length,ans=0;
        int[] a=new int[n];
        for(int i=0;i<n;i++)
            for(char c:words[i].toCharArray()) a[i]|=1<<(c-'a');
        for(int i=0;i<n;i++)
            for(int j=i+1;j<n;j++)
                if((a[i]&a[j])==0) ans=Math.max(ans,words[i].length()*words[j].length());
        return ans;
    }
}