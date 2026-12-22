class Twitter {
    Map<Integer,Set<Integer>> f=new HashMap<>();
    Map<Integer,List<int[]>> t=new HashMap<>();
    int time=0;

    public Twitter() {}

    public void postTweet(int userId,int tweetId) {
        t.computeIfAbsent(userId,k->new ArrayList<>()).add(new int[]{time++,tweetId});
    }

    public List<Integer> getNewsFeed(int userId) {
        PriorityQueue<int[]> q=new PriorityQueue<>((a,b)->b[0]-a[0]);
        Set<Integer> s=f.getOrDefault(userId,new HashSet<>());
        s.add(userId);
        for(int u:s) {
            List<int[]> a=t.get(u);
            if(a!=null) for(int i=Math.max(0,a.size()-10);i<a.size();i++) q.offer(a.get(i));
        }
        List<Integer> r=new ArrayList<>();
        while(!q.isEmpty()&&r.size()<10) r.add(q.poll()[1]);
        return r;
    }

    public void follow(int followerId,int followeeId) {
        if(followerId!=followeeId) f.computeIfAbsent(followerId,k->new HashSet<>()).add(followeeId);
    }

    public void unfollow(int followerId,int followeeId) {
        if(f.containsKey(followerId)) f.get(followerId).remove(followeeId);
    }
}