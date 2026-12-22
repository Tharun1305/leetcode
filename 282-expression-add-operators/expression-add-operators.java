class Solution {
    List<String> ans=new ArrayList<>();
    public List<String> addOperators(String num,int target) {
        dfs(num,target,0,0,0,new StringBuilder());
        return ans;
    }
    void dfs(String s,int target,int i,long val,long prev,StringBuilder b) {
        if(i==s.length()){
            if(val==target) ans.add(b.toString());
            return;
        }
        long n=0;
        int len=b.length();
        for(int j=i;j<s.length();++j){
            if(j>i&&s.charAt(i)=='0') break;
            n=n*10+s.charAt(j)-'0';
            if(i==0){
                b.append(n);
                dfs(s,target,j+1,n,n,b);
                b.setLength(len);
            }else{
                b.append('+').append(n);
                dfs(s,target,j+1,val+n,n,b);
                b.setLength(len);
                b.append('-').append(n);
                dfs(s,target,j+1,val-n,-n,b);
                b.setLength(len);
                b.append('*').append(n);
                dfs(s,target,j+1,val-prev+prev*n,prev*n,b);
                b.setLength(len);
            }
        }
    }
}