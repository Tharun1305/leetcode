class Solution {
    private int[] l,r,head,to,nxt;
    private char[] str,dfsStr;
    private int edgeIdx=0,dfsIdx=0;
    public boolean[] findAnswer(int[] parent,String s) {
        int n=s.length();
        str=s.toCharArray();
        l=new int[n];
        r=new int[n];
        head=new int[n];
        java.util.Arrays.fill(head,-1);
        to=new int[n];
        nxt=new int[n];
        int[] childCnt=new int[n];
        for(int i=1;i<n;++i) ++childCnt[parent[i]];
        int[][] children=new int[n][];
        for(int i=0;i<n;++i) children[i]=new int[childCnt[i]];
        int[] ptr=new int[n];
        for(int i=1;i<n;++i) children[parent[i]][ptr[parent[i]]++]=i;
        for(int i=0;i<n;++i) for(int j=childCnt[i]-1;j>=0;--j) addEdge(i,children[i][j]);
        dfsStr=new char[n];
        dfs(0);
        int m=2*n+3;
        char[] t=new char[m];
        t[0]='@';
        t[m-1]='$';
        int k=1;
        for(int i=0;i<n;++i) { t[k++]='#'; t[k++]=dfsStr[i]; }
        t[k]='#';
        int[] p=new int[m];
        int c=0,right=0;
        for(int i=1;i<m-1;++i) {
            int mir=2*c-i;
            if(i<right) p[i]=Math.min(right-i,p[mir]); else p[i]=0;
            while(t[i+1+p[i]]==t[i-1-p[i]]) ++p[i];
            if(i+p[i]>right) { c=i; right=i+p[i]; }
        }
        boolean[] ans=new boolean[n];
        for(int i=0;i<n;++i) {
            int len=r[i]-l[i]+1;
            int cen=l[i]+r[i]+2;
            ans[i]=p[cen]>=len;
        }
        return ans;
    }
    private void addEdge(int u,int v) { to[edgeIdx]=v; nxt[edgeIdx]=head[u]; head[u]=edgeIdx++; }
    private void dfs(int u) {
        l[u]=dfsIdx;
        for(int e=head[u];e!=-1;e=nxt[e]) dfs(to[e]);
        dfsStr[dfsIdx++]=str[u];
        r[u]=dfsIdx-1;
    }
}