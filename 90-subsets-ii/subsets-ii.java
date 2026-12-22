class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> a=new ArrayList<>();
        solve(nums,0,new ArrayList<>(),a);
        return a;
    }
    void solve(int[] n,int s,List<Integer> b,List<List<Integer>> a) {
        a.add(new ArrayList<>(b));
        for(int i=s;i<n.length;++i) {
            if(i>s&&n[i]==n[i-1]) continue;
            b.add(n[i]);
            solve(n,i+1,b,a);
            b.remove(b.size()-1);
        }
    }
}