class Solution {
    public int maxPoints(int[][] points) {
        int n=points.length,ans=0;
        for(int i=0;i<n;++i) {
            Map<String,Integer> m=new HashMap<>();
            int same=1,best=0;
            for(int j=i+1;j<n;++j) {
                int x=points[j][0]-points[i][0],y=points[j][1]-points[i][1];
                if(x==0&&y==0) {
                    ++same;
                    continue;
                }
                int g=gcd(x,y);
                x/=g;
                y/=g;
                if(x<0) {
                    x=-x;
                    y=-y;
                } else if(x==0) y=1;
                String s=x+","+y;
                m.put(s,m.getOrDefault(s,0)+1);
                best=Math.max(best,m.get(s));
            }
            ans=Math.max(ans,best+same);
        }
        return ans;
    }
    int gcd(int a,int b) {
        return b==0?Math.abs(a):gcd(b,a%b);
    }
}