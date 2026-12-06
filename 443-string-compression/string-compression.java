class Solution {
    public int compress(char[] chars){
        int idx=0,i=0,n=chars.length;
        while(i<n){
            char curr=chars[i];
            int count=0;
            while(i<n&&chars[i]==curr){
                ++i;
                ++count;
            }
            chars[idx++]=curr;
            if(count>1){
                for(char c:String.valueOf(count).toCharArray()){
                    chars[idx++]=c;
                }
            }
        }
        return idx;
    }
}