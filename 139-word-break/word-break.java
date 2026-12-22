class Solution {
    public boolean wordBreak(String s,List<String> wordDict) {
        Set<String> set=new HashSet<>(wordDict);
        boolean[] d=new boolean[s.length()+1];
        d[0]=true;
        for(int i=1;i<=s.length();++i)
            for(int j=0;j<i;++j)
                if(d[j]&&set.contains(s.substring(j,i))) {
                    d[i]=true;
                    break;
                }
        return d[s.length()];
    }
}