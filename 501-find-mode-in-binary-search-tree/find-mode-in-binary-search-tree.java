class Solution {
    int prev=Integer.MIN_VALUE,cnt=0,maxCnt=0,modeLen=0;
    int[] modes=new int[16];
    public int[] findMode(TreeNode root) {
        dfs(root);
        int[] ans=new int[modeLen];
        for(int i=0;i<modeLen;++i)ans[i]=modes[i];
        return ans;
    }
    void dfs(TreeNode node){
        if(node==null)return;
        dfs(node.left);
        if(node.val==prev)++cnt;
        else{prev=node.val;cnt=1;}
        if(cnt>maxCnt){maxCnt=cnt;modes[0]=prev;modeLen=1;}
        else if(cnt==maxCnt){
            if(modeLen==modes.length)modes=java.util.Arrays.copyOf(modes,modes.length<<1);
            modes[modeLen++]=prev;
        }
        dfs(node.right);
    }
}