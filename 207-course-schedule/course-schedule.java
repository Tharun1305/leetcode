class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        int[] inDegree = new int[numCourses];
        java.util.List<java.util.List<Integer>> adj = new java.util.ArrayList<>(numCourses);
        for (int i = 0; i < numCourses; ++i) {
            adj.add(new java.util.ArrayList<>());
        }
        for (int[] edge : prerequisites) {
            int course = edge[0];
            int prereq = edge[1];
            adj.get(prereq).add(course);
            ++inDegree[course];
        }
        java.util.Queue<Integer> q = new java.util.ArrayDeque<>();
        for (int i = 0; i < numCourses; ++i) {
            if (inDegree[i] == 0) q.offer(i);
        }
        int visited = 0;
        while (!q.isEmpty()) {
            int curr = q.poll();
            ++visited;
            for (int next : adj.get(curr)) {
                if (--inDegree[next] == 0) q.offer(next);
            }
        }
        return visited == numCourses;
    }
}