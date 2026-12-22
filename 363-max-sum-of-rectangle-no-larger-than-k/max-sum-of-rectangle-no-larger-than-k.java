class Solution {
    public int maxSumSubmatrix(int[][] a,int k) {
        int m=a.length,n=a[0].length,ans=Integer.MIN_VALUE;
        for(int l=0;l<n;l++){
            int[] s=new int[m];
            for(int r=l;r<n;r++){
                for(int i=0;i<m;i++) s[i]+=a[i][r];
                TreeSet<Integer> t=new TreeSet<>();
                t.add(0);
                int sum=0;
                for(int x:s){
                    sum+=x;
                    Integer y=t.ceiling(sum-k);
                    if(y!=null) ans=Math.max(ans,sum-y);
                    t.add(sum);
                }
                if(ans==k) return k;
            }
        }
        return ans;
    }
}