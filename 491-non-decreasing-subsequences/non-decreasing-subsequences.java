class Solution {
    public List<List<Integer>> findSubsequences(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        dfs(nums,0,new ArrayList<>(),ans);
        return ans;
    }
    void dfs(int[] nums,int start,List<Integer> cur,List<List<Integer>> ans){
        if(cur.size()>=2)ans.add(new ArrayList<>(cur));
        boolean[] used=new boolean[201];
        for(int i=start,n=nums.length;i<n;++i){
            int v=nums[i];
            if((!cur.isEmpty()&&v<cur.get(cur.size()-1))||used[v+100])continue;
            used[v+100]=true;
            cur.add(v);
            dfs(nums,i+1,cur,ans);
            cur.remove(cur.size()-1);
        }
    }
}