class Solution {
    public double[] calcEquation(List<List<String>> equations,double[] values,List<List<String>> queries){
        Map<String,Map<String,Double>> graph=new HashMap<>();
        for(int i=0;i<equations.size();++i){
            String u=equations.get(i).get(0),v=equations.get(i).get(1);
            double val=values[i];
            graph.computeIfAbsent(u,k->new HashMap<>()).put(v,val);
            graph.computeIfAbsent(v,k->new HashMap<>()).put(u,1.0/val);
        }
        double[] ans=new double[queries.size()];
        for(int i=0;i<queries.size();++i){
            String src=queries.get(i).get(0),dst=queries.get(i).get(1);
            if(!graph.containsKey(src)||!graph.containsKey(dst)){
                ans[i]=-1.0;
            }else if(src.equals(dst)){
                ans[i]=1.0;
            }else{
                ans[i]=dfs(graph,src,dst,new HashSet<>());
            }
        }
        return ans;
    }
    private double dfs(Map<String,Map<String,Double>> graph,String curr,String target,Set<String> visited){
        if(curr.equals(target)) return 1.0;
        visited.add(curr);
        Map<String,Double> neighbors=graph.get(curr);
        for(Map.Entry<String,Double> entry:neighbors.entrySet()){
            String next=entry.getKey();
            if(!visited.contains(next)){
                double res=dfs(graph,next,target,visited);
                if(res!=-1.0) return entry.getValue()*res;
            }
        }
        return -1.0;
    }
}