class Solution {
    public boolean canIWin(int maxChoosableInteger,int desiredTotal) {
        if(desiredTotal<=0)return true;
        int sum=maxChoosableInteger*(maxChoosableInteger+1)/2;
        if(sum<desiredTotal)return false;
        byte[] memo=new byte[1<<maxChoosableInteger];
        return dfs(maxChoosableInteger,desiredTotal,0,memo);
    }
    boolean dfs(int m,int rem,int mask,byte[] memo){
        if(memo[mask]!=0)return memo[mask]==1;
        for(int i=m;i>=1;i--){
            int bit=1<<(i-1);
            if((mask&bit)==0){
                if(i>=rem||!dfs(m,rem-i,mask|bit,memo)){memo[mask]=1;return true;}
            }
        }
        memo[mask]=2;
        return false;
    }
}