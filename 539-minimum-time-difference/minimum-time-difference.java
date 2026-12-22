class Solution {
    public int findMinDifference(List<String> timePoints) {
        boolean[] seen=new boolean[1440];
        for(String t:timePoints){
            int m=((t.charAt(0)-'0')*10+(t.charAt(1)-'0'))*60+(t.charAt(3)-'0')*10+(t.charAt(4)-'0');
            if(seen[m])return 0;
            seen[m]=true;
        }
        int first=-1,prev=-1,ans=1440;
        for(int i=0;i<1440;++i){
            if(!seen[i])continue;
            if(first==-1)first=i;
            else ans=Math.min(ans,i-prev);
            prev=i;
        }
        return Math.min(ans,1440-prev+first);
    }
}