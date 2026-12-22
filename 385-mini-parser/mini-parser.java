class Solution {
    public NestedInteger deserialize(String s) {
        if(s.isEmpty()) return null;
        if(s.charAt(0)!='[') return new NestedInteger(Integer.parseInt(s));

        Stack<NestedInteger> st=new Stack<>();
        NestedInteger c=null;
        int l=0;

        for(int r=0;r<s.length();r++){
            char ch=s.charAt(r);

            if(ch=='['){
                if(c!=null) st.push(c);
                c=new NestedInteger();
                l=r+1;
            }else if(ch==']'){
                String n=s.substring(l,r);
                if(!n.isEmpty()) c.add(new NestedInteger(Integer.parseInt(n)));
                if(!st.isEmpty()){
                    NestedInteger p=st.pop();
                    p.add(c);
                    c=p;
                }
                l=r+1;
            }else if(ch==','){
                if(s.charAt(r-1)!=']'){
                    c.add(new NestedInteger(Integer.parseInt(s.substring(l,r))));
                }
                l=r+1;
            }
        }
        return c;
    }
}