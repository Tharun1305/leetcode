class Solution {
    public int minLights(int[] lights) {
        int n=lights.length,diff[]=new int[n+1];
        for(int i=0;i<n;++i) {
            if(lights[i]>0) {
                ++diff[Math.max(0,i-lights[i])];
                --diff[Math.min(n-1,i+lights[i])+1];
            }
        }
        int active=0,add=0,i=0;
        while(i<n) {
            active+=diff[i];
            if(active==0) { ++add; active+=(i+1<n?diff[i+1]:0)+(i+2<n?diff[i+2]:0); i+=3; }
            else ++i;
        }
        return add;
    }
}