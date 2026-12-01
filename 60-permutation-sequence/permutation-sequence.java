class Solution {
    void swap(char[] s,int i,int j) {
        char c=s[i];
        s[i]=s[j];
        s[j]=c;
    }

    void helper(char[] s,int i,List<String> a) {
        if(i==s.length) {
            a.add(new String(s));
            return;
        }

        for(int j=i;j<s.length;++j) {
            swap(s,i,j);
            helper(s,i+1,a);
            swap(s,i,j);
        }
    }

    public String getPermutation(int n,int k) {
        String s="";
        List<String> a=new ArrayList<>();

        for(int i=1;i<=n;++i) s+=i;

        helper(s.toCharArray(),0,a);
        Collections.sort(a);

        return a.get(k-1);
    }
}