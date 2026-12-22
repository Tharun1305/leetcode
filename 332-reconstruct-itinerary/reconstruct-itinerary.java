class Solution {
    Map<String,PriorityQueue<String>> m=new HashMap<>();
    List<String> r=new ArrayList<>();

    public List<String> findItinerary(List<List<String>> tickets) {
        for(List<String> t:tickets) m.computeIfAbsent(t.get(0),k->new PriorityQueue<>()).offer(t.get(1));
        dfs("JFK");
        Collections.reverse(r);
        return r;
    }

    void dfs(String s) {
        PriorityQueue<String> q=m.get(s);
        while(q!=null&&!q.isEmpty()) dfs(q.poll());
        r.add(s);
    }
}