class Solution {
    public int[] topKFrequent(int[] nums,int k) {
        Map<Integer,Integer> m=new HashMap<>();
        for(int x:nums) m.put(x,m.getOrDefault(x,0)+1);
        List<Integer>[] a=new List[nums.length+1];
        for(int x:m.keySet()) {
            int f=m.get(x);
            if(a[f]==null) a[f]=new ArrayList<>();
            a[f].add(x);
        }
        int[] r=new int[k];
        int j=0;
        for(int i=a.length-1;i>=0&&j<k;i--)
            if(a[i]!=null) for(int x:a[i]) {
                r[j++]=x;
                if(j==k) break;
            }
        return r;
    }
}