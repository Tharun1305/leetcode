class Solution {
    public int maxVowels(String s,int k){
        int count=0,maxCount=0,n=s.length();
        for(int i=0;i<n;++i){
            if(isVowel(s.charAt(i))) ++count;
            if(i>=k&&isVowel(s.charAt(i-k))) --count;
            maxCount=Math.max(maxCount,count);
        }
        return maxCount;
    }
    private boolean isVowel(char c){
        return c=='a'||c=='e'||c=='i'||c=='o'||c=='u';
    }
}