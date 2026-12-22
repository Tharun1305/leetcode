class Solution {
    public List<String> findAllConcatenatedWordsInADict(String[] words) {
        Arrays.sort(words,(a,b)->a.length()-b.length());
        Set<String> dict=new HashSet<>();
        List<String> ans=new ArrayList<>();
        for(String w:words){
            if(w.length()>0&&canForm(w,dict))ans.add(w);
            dict.add(w);
        }
        return ans;
    }
    boolean canForm(String w,Set<String> dict){
        if(dict.isEmpty())return false;
        int n=w.length();
        boolean[] dp=new boolean[n+1];
        dp[0]=true;
        for(int i=1;i<=n;++i){
            for(int j=0;j<i;++j){
                if(dp[j]&&dict.contains(w.substring(j,i))){dp[i]=true;break;}
            }
        }
        return dp[n];
    }
}