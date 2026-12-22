class Solution {
    int[] a,t;
    public List<Integer> countSmaller(int[] nums) {
        int n=nums.length;
        a=new int[n];
        t=new int[n];
        int[] b=new int[n],c=new int[n];
        for(int i=0;i<n;i++){b[i]=nums[i];c[i]=i;}
        sort(b,c,0,n-1);
        Integer[] r=new Integer[n];
        for(int i=0;i<n;i++) r[i]=a[i];
        return Arrays.asList(r);
    }
    void sort(int[] b,int[] c,int l,int h) {
        if(l>=h) return;
        int m=(l+h)/2;
        sort(b,c,l,m);
        sort(b,c,m+1,h);
        int i=l,j=m+1,k=l;
        while(i<=m&&j<=h) {
            if(b[c[i]]<=b[c[j]]) {
                a[c[i]]+=j-m-1;
                t[k++]=c[i++];
            } else t[k++]=c[j++];
        }
        while(i<=m){a[c[i]]+=j-m-1;t[k++]=c[i++];}
        while(j<=h) t[k++]=c[j++];
        for(i=l;i<=h;i++) c[i]=t[i];
    }
}