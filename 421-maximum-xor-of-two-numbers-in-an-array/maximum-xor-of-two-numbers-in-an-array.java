class Solution {
    public int findMaximumXOR(int[] nums) {
        int max=0;
        for(int x:nums)if(x>max)max=x;
        int high=31-Integer.numberOfLeadingZeros(max),res=0,mask=0;
        if(max==0)return 0;
        Set<Integer> s=new HashSet<>(nums.length);
        for(int i=high;i>=0;--i){
            mask|=1<<i;
            int cand=res|(1<<i);
            s.clear();
            for(int x:nums){
                int p=x&mask;
                if(s.contains(p^cand)){res=cand;break;}
                s.add(p);
            }
        }
        return res;
    }
}