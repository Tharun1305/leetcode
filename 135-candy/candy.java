class Solution {
    public int candy(int[] ratings) {
        int n=ratings.length,a=n;
        int[] d=new int[n];
        Arrays.fill(d,1);
        for(int i=1;i<n;++i)
            if(ratings[i]>ratings[i-1]) d[i]=d[i-1]+1;
        for(int i=n-2;i>=0;--i)
            if(ratings[i]>ratings[i+1]) d[i]=Math.max(d[i],d[i+1]+1);
        for(int x:d) a+=x-1;
        return a;
    }
}