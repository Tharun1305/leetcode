class Solution {
    public int minMutation(String startGene,String endGene,String[] bank) {
        if(startGene.equals(endGene))return 0;
        int n=bank.length,steps=0;
        boolean[] vis=new boolean[n];
        Queue<String> q=new ArrayDeque<>();
        q.offer(startGene);
        while(!q.isEmpty()){
            int sz=q.size();
            for(int i=0;i<sz;++i){
                String cur=q.poll();
                if(cur.equals(endGene))return steps;
                for(int j=0;j<n;++j){
                    if(!vis[j]&&diff(cur,bank[j])){vis[j]=true;q.offer(bank[j]);}
                }
            }
            ++steps;
        }
        return -1;
    }
    boolean diff(String a,String b){
        int d=0;
        for(int i=0;i<8;++i)if(a.charAt(i)!=b.charAt(i)&&++d>1)return false;
        return d==1;
    }
}