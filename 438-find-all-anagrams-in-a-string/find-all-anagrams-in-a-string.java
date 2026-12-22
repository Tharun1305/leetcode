class Solution {
    public List<Integer> findAnagrams(String s,String p) {
        int n=s.length(),m=p.length();
        List<Integer> res=new ArrayList<>();
        if(n<m)return res;
        int[] cnt=new int[26];
        for(int i=0;i<m;++i)++cnt[p.charAt(i)-'a'];
        int l=0,r=0,rem=m;
        while(r<n){
            if(cnt[s.charAt(r++)-'a']-->0)--rem;
            if(rem==0)res.add(l);
            if(r-l==m&&cnt[s.charAt(l++)-'a']++>=0)++rem;
        }
        return res;
    }
}