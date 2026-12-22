class Solution {
    public int findRadius(int[] houses,int[] heaters) {
        Arrays.sort(houses);
        Arrays.sort(heaters);
        int i=0,j=0,n=houses.length,m=heaters.length,ans=0;
        while(i<n){
            while(j+1<m&&Math.abs(heaters[j+1]-houses[i])<=Math.abs(heaters[j]-houses[i]))++j;
            int d=Math.abs(heaters[j]-houses[i]);
            if(d>ans)ans=d;
            ++i;
        }
        return ans;
    }
}