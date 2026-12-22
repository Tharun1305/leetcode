class Solution {
    public int findPairs(int[] nums,int k) {
        if(k<0)return 0;
        java.util.HashMap<Integer,Integer> map=new java.util.HashMap<>();
        for(int x:nums)map.put(x,map.getOrDefault(x,0)+1);
        int ans=0;
        for(java.util.Map.Entry<Integer,Integer> e:map.entrySet()){
            int val=e.getKey(),cnt=e.getValue();
            if(k==0){if(cnt>1)++ans;}
            else if(map.containsKey(val+k))++ans;
        }
        return ans;
    }
}