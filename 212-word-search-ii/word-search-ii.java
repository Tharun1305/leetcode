class Solution {
    class Node {
        Node[] next=new Node[26];
        String word;
    }
    Node root=new Node();
    List<String> ans=new ArrayList<>();
    public List<String> findWords(char[][] board,String[] words) {
        for(String w:words){
            Node p=root;
            for(char c:w.toCharArray()){
                int i=c-'a';
                if(p.next[i]==null) p.next[i]=new Node();
                p=p.next[i];
            }
            p.word=w;
        }
        for(int i=0;i<board.length;++i)
            for(int j=0;j<board[0].length;++j)
                dfs(board,i,j,root);
        return ans;
    }
    void dfs(char[][] b,int i,int j,Node p){
        if(i<0||j<0||i==b.length||j==b[0].length||b[i][j]=='#') return;
        int k=b[i][j]-'a';
        p=p.next[k];
        if(p==null) return;
        if(p.word!=null){
            ans.add(p.word);
            p.word=null;
        }
        char c=b[i][j];
        b[i][j]='#';
        dfs(b,i+1,j,p);
        dfs(b,i-1,j,p);
        dfs(b,i,j+1,p);
        dfs(b,i,j-1,p);
        b[i][j]=c;
    }
}