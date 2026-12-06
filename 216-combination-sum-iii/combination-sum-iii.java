class Solution {
    public List<List<Integer>> combinationSum3(int k,int n){
        List<List<Integer>> res=new ArrayList<>();
        backtrack(res,new ArrayList<>(),k,n,1);
        return res;
    }
    private void backtrack(List<List<Integer>> res,List<Integer> curr,int k,int rem,int start){
        if(curr.size()==k){
            if(rem==0) res.add(new ArrayList<>(curr));
            return;
        }
        for(int i=start;i<=9;++i){
            if(i>rem) break;
            curr.add(i);
            backtrack(res,curr,k,rem-i,i+1);
            curr.remove(curr.size()-1);
        }
    }
}