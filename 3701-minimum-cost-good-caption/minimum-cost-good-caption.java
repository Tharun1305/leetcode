class Solution {
    public String minCostGoodCaption(String caption) {
        int n=caption.length();
        if(n<3) return "";
        char[] s=caption.toCharArray();
        final int INF=1000000000;
        int[][] f=new int[n+1][26];
        int[] minF=new int[n+1];
        int[] bestK=new int[n+1];
        java.util.Arrays.fill(f[n],INF);
        minF[n]=0;
        bestK[n]=0;
        for(int i=n-1;i>=0;i--) {
            int mn=INF,bk=0;
            for(int c=0;c<26;c++) {
                int best=INF;
                int d=Math.abs(s[i]-'a'-c);
                if(i+1<n&&f[i+1][c]<INF) best=f[i+1][c]+d;
                if(i+3<=n&&minF[i+3]<INF) {
                    int d3=d+Math.abs(s[i+1]-'a'-c)+Math.abs(s[i+2]-'a'-c);
                    best=Math.min(best,d3+minF[i+3]);
                }
                f[i][c]=best;
                if(best<mn) { mn=best; bk=c; }
            }
            minF[i]=mn;
            bestK[i]=bk;
        }
        if(minF[0]>=INF) return "";
        char[] res=new char[n];
        int i=0,c=bestK[0];
        while(i<n) {
            int d=Math.abs(s[i]-'a'-c);
            int extendCost=(i+1<n&&f[i+1][c]<INF)?f[i+1][c]+d:INF;
            int jumpCost=INF;
            if(i+3<=n&&minF[i+3]<INF) jumpCost=d+Math.abs(s[i+1]-'a'-c)+Math.abs(s[i+2]-'a'-c)+minF[i+3];
            boolean jump;
            if(jumpCost<extendCost) jump=true; else if(extendCost<jumpCost) jump=false; else jump=(i+3<n&&bestK[i+3]<c);
            if(jump) {
                res[i]=res[i+1]=res[i+2]=(char)('a'+c);
                i+=3;
                if(i<n) c=bestK[i];
            } else {
                res[i]=(char)('a'+c);
                i++;
            }
        }
        return new String(res);
    }
}