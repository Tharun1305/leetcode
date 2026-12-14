class Solution {
    public int findInMountainArray(int target, MountainArray mountainArr) {
        int n=mountainArr.length(),lo=0,hi=n-1;
        while(lo<hi){
            int mid=lo+(hi-lo)/2;
            if(mountainArr.get(mid)<mountainArr.get(mid+1))lo=++mid;
            else hi=mid;
        }
        int peak=lo,ans=bs(mountainArr,target,0,peak,true);
        return ans!=-1?ans:bs(mountainArr,target,peak+1,n-1,false);
    }
    int bs(MountainArray a,int t,int lo,int hi,boolean asc){
        while(lo<=hi){
            int mid=lo+(hi-lo)/2,v=a.get(mid);
            if(v==t)return mid;
            if(asc?v<t:v>t)lo=++mid;
            else hi=--mid;
        }
        return -1;
    }
}