class Solution {
    public List<Integer> largestDivisibleSubset(int[] nums) {
        int n=nums.length;
        Arrays.sort(nums);
        int[] d=new int[n],p=new int[n];
        Arrays.fill(d,1);
        Arrays.fill(p,-1);
        int m=0,k=0;
        for(int i=0;i<n;++i) {
            for(int j=0;j<i;++j) if(nums[i]%nums[j]==0&&d[j]+1>d[i]) {
                d[i]=d[j]+1;
                p[i]=j;
            }
            if(d[i]>m) {
                m=d[i];
                k=i;
            }
        }
        List<Integer> r=new ArrayList<>();
        while(k!=-1) {
            r.add(nums[k]);
            k=p[k];
        }
        return r;
    }
}