class Twitter {
    private final Map<Integer,Set<Integer>> f=new HashMap<>();
    private final Map<Integer,List<int[]>> t=new HashMap<>();
    private int time=0;
    public Twitter() {}
    public void postTweet(int userId,int tweetId) {
        t.computeIfAbsent(userId,k->new ArrayList<>()).add(new int[]{++time,tweetId});
    }
    public List<Integer> getNewsFeed(int userId) {
        PriorityQueue<int[]> q=new PriorityQueue<>((a,b)->b[0]-a[0]);
        Set<Integer> s=f.getOrDefault(userId,new HashSet<>());
        s.add(userId);
        for(int u:s) {
            List<int[]> l=t.get(u);
            if(l!=null) for(int i=l.size()-1;i>=0&&l.size()-1-i<10;--i) q.offer(l.get(i));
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