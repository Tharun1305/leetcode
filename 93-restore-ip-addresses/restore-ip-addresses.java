class Solution {
    public List<String> restoreIpAddresses(String s) {
        List<String> a=new ArrayList<>();
        solve(s,0,0,"",a);
        return a;
    }
    void solve(String s,int i,int n,String p,List<String> a) {
        if(n==4) {
            if(i==s.length()) a.add(p.substring(1));
            return;
        }
        for(int j=i;j<s.length()&&j<i+3;++j) {
            if(j>i&&s.charAt(i)=='0') break;
            String t=s.substring(i,j+1);
            if(Integer.parseInt(t)>255) break;
            solve(s,j+1,n+1,p+"."+t,a);
        }
    }
}