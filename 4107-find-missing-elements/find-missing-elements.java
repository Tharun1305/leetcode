class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        int min=101,max=0;
        boolean[] seen=new boolean[101];
        for(int i=0;i<nums.length;++i) {
            if(nums[i]<min) min=nums[i];
            if(nums[i]>max) max=nums[i];
            seen[nums[i]]=true;
        }
        List<Integer> res=new ArrayList<>();
        for(int i=min;i<=max;++i) if(!seen[i]) res.add(i);
        return res;
    }
}