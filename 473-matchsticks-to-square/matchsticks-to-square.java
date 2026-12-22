class Solution {
    public boolean makesquare(int[] matchsticks) {
        int n=matchsticks.length;
        if(n<4)return false;
        long sum=0;
        for(int x:matchsticks)sum+=x;
        if(sum%4!=0)return false;
        int side=(int)(sum/4);
        int[] a=matchsticks.clone();
        java.util.Arrays.sort(a);
        if(a[n-1]>side)return false;
        int[] sides=new int[4];
        return dfs(a,n-1,sides,side);
    }
    boolean dfs(int[] a,int idx,int[] sides,int target){
        if(idx<0)return sides[0]==target&&sides[1]==target&&sides[2]==target&&sides[3]==target;
        int cur=a[idx];
        for(int i=0;i<4;i++){
            if(sides[i]+cur>target)continue;
            sides[i]+=cur;
            if(dfs(a,idx-1,sides,target))return true;
            sides[i]-=cur;
            if(sides[i]==0)break;
        }
        return false;
    }
}