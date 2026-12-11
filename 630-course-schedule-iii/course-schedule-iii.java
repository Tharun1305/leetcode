class Solution {
    public int scheduleCourse(int[][] courses) {
        Arrays.sort(courses, (a, b) -> Integer.compare(a[1], b[1]));
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a, b) -> Integer.compare(b, a));
        int time = 0;
        for (int[] course : courses) {
            if (time + course[0] <= course[1]) {
                maxHeap.offer(course[0]);
                time += course[0];
            } else if (!maxHeap.isEmpty() && maxHeap.peek() > course[0]) {
                time += course[0] - maxHeap.poll();
                maxHeap.offer(course[0]);
            }
        }
        return maxHeap.size();
    }
}