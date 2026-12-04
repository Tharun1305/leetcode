
class Solution {
    class Event implements Comparable<Event> {
        int time;
        int[] rect;

        Event(int time,int[] rect) {
            this.time=time;
            this.rect=rect;
        }

        public int compareTo(Event e) {
            if(time!=e.time) return Integer.compare(time,e.time);
            return Integer.compare(rect[0],e.rect[0]);
        }
    }

    public boolean isRectangleCover(int[][] rectangles) {
        PriorityQueue<Event> pq=new PriorityQueue<>();
        int[] border={Integer.MAX_VALUE,Integer.MIN_VALUE};
        for(int[] r:rectangles) {
            pq.offer(new Event(r[0],r));
            pq.offer(new Event(r[2],r));
            border[0]=Math.min(border[0],r[1]);
            border[1]=Math.max(border[1],r[3]);
        }
        TreeSet<int[]> set=new TreeSet<>((a,b)->a[3]<=b[1]?-1:b[3]<=a[1]?1:0);
        int range=0;
        while(!pq.isEmpty()) {
            int time=pq.peek().time;
            while(!pq.isEmpty()&&pq.peek().time==time) {
                int[] r=pq.poll().rect;
                if(time==r[2]) {
                    set.remove(r);
                    range-=r[3]-r[1];
                } else {
                    if(!set.add(r)) return false;
                    range+=r[3]-r[1];
                }
            }
            if(!pq.isEmpty()&&range!=border[1]-border[0]) return false;
        }
        return true;
    }
}
