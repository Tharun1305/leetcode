class Solution {
    public int maxPoints(int[][] p) {
        int n=p.length,ans=1;
        for(int i=0;i<n;++i) {
            Map<String,Integer> m=new HashMap<>();
            int b=0;
            for(int j=i+1;j<n;++j) {
                int x=p[j][0]-p[i][0];
                int y=p[j][1]-p[i][1];
                int g=gcd(x,y);
                x/=g;
                y/=g;
                if(x<0) {
                    x=-x;
                    y=-y;
                } else if(x==0) {
                    y=1;
                }
                String k=x+","+y;
                int c=m.getOrDefault(k,0)+1;
                m.put(k,c);
                b=Math.max(b,c);
            }
            ans=Math.max(ans,b+1);
        }
        return ans;
    }

    int gcd(int a,int b) {
        return b==0?Math.abs(a):gcd(b,a%b);
    }
}