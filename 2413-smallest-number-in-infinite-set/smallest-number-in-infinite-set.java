class SmallestInfiniteSet{
    private int curr;
    private PriorityQueue<Integer> pq;
    private Set<Integer> seen;

    public SmallestInfiniteSet(){
        curr=1;
        pq=new PriorityQueue<>();
        seen=new HashSet<>();
    }

    public int popSmallest(){
        if(!pq.isEmpty()){
            int val=pq.poll();
            seen.remove(val);
            return val;
        }
        return curr++;
    }

    public void addBack(int num){
        if(num<curr&&seen.add(num)) pq.offer(num);
    }
}