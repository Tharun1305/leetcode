class Solution {
    List<String> a=new ArrayList<>();
    Map<Integer,List<String>> m=new HashMap<>();
    public List<String> wordBreak(String s,List<String> wordDict) {
        Set<String> set=new HashSet<>(wordDict);
        return dfs(s,0,set);
    }
    List<String> dfs(String s,int i,Set<String> set) {
        if(m.containsKey(i)) return m.get(i);
        List<String> a=new ArrayList<>();
        if(i==s.length()) {
            a.add("");
            return a;
        }
        for(int j=i+1;j<=s.length();++j) {
            String t=s.substring(i,j);
            if(set.contains(t))
                for(String x:dfs(s,j,set))
                    a.add(t+(x.isEmpty()?"":" ")+x);
        }
        m.put(i,a);
        return a;
    }
}