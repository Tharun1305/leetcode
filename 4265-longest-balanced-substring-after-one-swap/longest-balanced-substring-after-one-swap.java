class Solution {
    public int longestBalanced(String s) {
        int n=s.length(),z=0,o=0,ans=0;
        for(char c:s.toCharArray()) {
            if(c=='0') ++z;
            else ++o;
        }
        ArrayList<Integer>[] p=new ArrayList[2*n+1];
        ArrayList<Integer>[] a=new ArrayList[2*n+1];
        ArrayList<Integer>[] b=new ArrayList[2*n+1];
        for(int i=0;i<=2*n;++i) {
            p[i]=new ArrayList<>();
            a[i]=new ArrayList<>();
            b[i]=new ArrayList<>();
        }
        int sum=0,x=0,y=0;
        p[n].add(-1);
        a[n].add(0);
        b[n].add(0);
        for(int i=0;i<n;++i) {
            if(s.charAt(i)=='1') {
                ++sum;
                ++y;
            } else {
                --sum;
                ++x;
            }
            int id=sum+n;
            if(!p[id].isEmpty()) ans=Math.max(ans,i-p[id].get(0));
            int t=sum-2+n;
            if(t>=0&&t<=2*n) {
                int j=first(a[t],x-z);
                if(j<a[t].size()) ans=Math.max(ans,i-p[t].get(j));
            }
            t=sum+2+n;
            if(t>=0&&t<=2*n) {
                int j=first(b[t],y-o);
                if(j<b[t].size()) ans=Math.max(ans,i-p[t].get(j));
            }
            p[id].add(i);
            a[id].add(x);
            b[id].add(y);
        }
        return ans;
    }
    int first(ArrayList<Integer> a,int v) {
        int l=0,r=a.size();
        while(l<r) {
            int m=(l+r)>>>1;
            if(a.get(m)<=v) l=m+1;
            else r=m;
        }
        return l;
    }
}