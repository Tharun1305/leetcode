class Solution {
    public boolean checkSubarraySum(int[] nums,int k) {
        java.util.HashMap<Integer,Integer> map=new java.util.HashMap<>();
        map.put(0,-1);
        int sum=0;
        for(int i=0;i<nums.length;++i){
            sum=(sum+nums[i])%k;
            Integer prev=map.get(sum);
            if(prev!=null){if(i-prev>=2)return true;}
            else map.put(sum,i);
        }
        return false;
    }
}