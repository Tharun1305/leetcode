class Solution {
    public String removeDuplicateLetters(String s) {
        int[] a=new int[26];
        boolean[] b=new boolean[26];
        for(int i=0;i<s.length();i++) a[s.charAt(i)-'a']=i;
        Stack<Character> st=new Stack<>();
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(b[c-'a']) continue;
            while(!st.isEmpty()&&c<st.peek()&&i<a[st.peek()-'a']) b[st.pop()-'a']=false;
            st.push(c);
            b[c-'a']=true;
        }
        StringBuilder r=new StringBuilder();
        for(char c:st) r.append(c);
        return r.toString();
    }
}