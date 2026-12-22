class Solution {
    public String findLongestWord(String s,List<String> dictionary) {
        String ans="";
        for(String w:dictionary){
            int wl=w.length(),al=ans.length();
            if(wl<al||(wl==al&&w.compareTo(ans)>=0))continue;
            if(isSub(w,s))ans=w;
        }
        return ans;
    }
    boolean isSub(String a,String b){
        int i=0,j=0,al=a.length(),bl=b.length();
        while(i<al&&j<bl){if(a.charAt(i)==b.charAt(j))++i;++j;}
        return i==al;
    }
}