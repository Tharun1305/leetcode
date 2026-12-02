class MedianFinder {
    PriorityQueue<Integer> a=new PriorityQueue<>(Collections.reverseOrder());
    PriorityQueue<Integer> b=new PriorityQueue<>();

    public void addNum(int num) {
        a.add(num);
        b.add(a.poll());
        if(b.size()>a.size()) a.add(b.poll());
    }

    public double findMedian() {
        return a.size()>b.size()?a.peek():((long)a.peek()+b.peek())/2.0;
    }
}