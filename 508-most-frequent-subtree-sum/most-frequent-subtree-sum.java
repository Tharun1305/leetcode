class Solution {
    java.util.HashMap<Integer,Integer> cnt=new java.util.HashMap<>();
    int maxFreq=0,freqCount=0;
    public int[] findFrequentTreeSum(TreeNode root) {
        dfs(root);
        int[] ans=new int[freqCount];
        int k=0;
        for(java.util.Map.Entry<Integer,Integer> e:cnt.entrySet()){
            if(e.getValue()==maxFreq)ans[k++]=e.getKey();
        }
        return ans;
    }
    int dfs(TreeNode node){
        if(node==null)return 0;
        int sum=node.val+dfs(node.left)+dfs(node.right);
        int f=cnt.getOrDefault(sum,0)+1;
        cnt.put(sum,f);
        if(f>maxFreq){maxFreq=f;freqCount=1;}
        else if(f==maxFreq)++freqCount;
        return sum;
    }
}