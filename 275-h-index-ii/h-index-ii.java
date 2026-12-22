class Solution {
    public int hIndex(int[] citations) {
        int l=0,r=citations.length-1,n=citations.length;
        while(l<=r){
            int m=l+(r-l)/2;
            if(citations[m]>=n-m) r=m-1;
            else l=m+1;
        }
        return n-l;
    }
}