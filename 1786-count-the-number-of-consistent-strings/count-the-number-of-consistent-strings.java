class Solution {
    public int countConsistentStrings(String allowed,String[] words) {
        int mask=0,ans=0;
        for(int i=0;i<allowed.length();++i) mask|=1<<(allowed.charAt(i)-'a');
        for(int i=0;i<words.length;++i) {
            boolean ok=true;
            for(int j=0;j<words[i].length();++j) {
                if((mask&(1<<(words[i].charAt(j)-'a')))==0) { ok=false; break; }
            }
            if(ok) ++ans;
        }
        return ans;
    }
}