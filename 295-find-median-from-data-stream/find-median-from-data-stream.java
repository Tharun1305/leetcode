class MedianFinder {
    PriorityQueue<Integer> a=new PriorityQueue<>((x,y)->y-x);
    PriorityQueue<Integer> b=new PriorityQueue<>();

    public MedianFinder() {}

    public void addNum(int num) {
        a.offer(num);
        b.offer(a.poll());
        if(b.size()>a.size()) a.offer(b.poll());
    }

    public double findMedian() {
        return a.size()>b.size()?a.peek():(a.peek()+b.peek())/2.0;
    }
}