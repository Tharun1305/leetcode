class WordDictionary {
    class Node {
        Node[] c=new Node[26];
        boolean end;
    }
    Node root=new Node();
    public void addWord(String word) {
        Node p=root;
        for(char x:word.toCharArray()) {
            int i=x-'a';
            if(p.c[i]==null) p.c[i]=new Node();
            p=p.c[i];
        }
        p.end=true;
    }
    public boolean search(String word) {
        return dfs(word,0,root);
    }
    boolean dfs(String s,int i,Node p) {
        if(i==s.length()) return p.end;
        char x=s.charAt(i);
        if(x=='.') {
            for(Node n:p.c)
                if(n!=null&&dfs(s,i+1,n)) return true;
            return false;
        }
        return p.c[x-'a']!=null&&dfs(s,i+1,p.c[x-'a']);
    }
}