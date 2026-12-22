class Solution {
    List<List<String>> a=new ArrayList<>();
    List<String> b=new ArrayList<>();
    public List<List<String>> partition(String s) {
        dfs(s,0);
        return a;
    }
    void dfs(String s,int i) {
        if(i==s.length()) {
            a.add(new ArrayList<>(b));
            return;
        }
        for(int j=i;j<s.length();++j) {
            if(check(s,i,j)) {
                b.add(s.substring(i,j+1));
                dfs(s,j+1);
                b.remove(b.size()-1);
            }
        }
    }
    boolean check(String s,int l,int r) {
        while(l<r)
            if(s.charAt(l++)!=s.charAt(r--)) return false;
        return true;
    }
}