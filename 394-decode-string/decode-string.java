class Solution {
    public String decodeString(String s){
        Deque<Integer> countStack=new ArrayDeque<>();
        Deque<StringBuilder> strStack=new ArrayDeque<>();
        StringBuilder curr=new StringBuilder();
        int k=0;
        for(int i=0;i<s.length();++i){
            char c=s.charAt(i);
            if(Character.isDigit(c)){
                k=k*10+(c-'0');
            }else if(c=='['){
                countStack.offerLast(k);
                strStack.offerLast(curr);
                curr=new StringBuilder();
                k=0;
            }else if(c==']'){
                int repeat=countStack.pollLast();
                StringBuilder prev=strStack.pollLast();
                for(int j=0;j<repeat;++j){
                    prev.append(curr);
                }
                curr=prev;
            }else{
                curr.append(c);
            }
        }
        return curr.toString();
    }
}