class Solution {
    int[] pref;
    int total;
    java.util.Random rng=new java.util.Random();
    public Solution(int[] w) {
        pref=new int[w.length];
        int sum=0;
        for(int i=0;i<w.length;++i){sum+=w[i];pref[i]=sum;}
        total=sum;
    }
    public int pickIndex() {
        int r=rng.nextInt(total)+1;
        int lo=0,hi=pref.length-1;
        while(lo<hi){
            int mid=lo+(hi-lo)/2;
            if(pref[mid]<r)lo=mid+1;
            else hi=mid;
        }
        return lo;
    }
}