class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        int[] inDegree = new int[numCourses];
        int[][] adj = new int[numCourses][];
        int[] edgeCount = new int[numCourses];
        for (int i = 0; i < prerequisites.length; ++i) ++edgeCount[prerequisites[i][1]];
        for (int i = 0; i < numCourses; ++i) adj[i] = new int[edgeCount[i]];
        int[] ptr = new int[numCourses];
        for (int i = 0; i < prerequisites.length; ++i) {
            int course = prerequisites[i][0];
            int prereq = prerequisites[i][1];
            adj[prereq][ptr[prereq]++] = course;
            ++inDegree[course];
        }
        int[] queue = new int[numCourses];
        int head = 0, tail = 0;
        for (int i = 0; i < numCourses; ++i) {
            if (inDegree[i] == 0) queue[tail++] = i;
        }
        int[] order = new int[numCourses];
        int idx = 0;
        while (head < tail) {
            int curr = queue[head++];
            order[idx++] = curr;
            int[] nexts = adj[curr];
            for (int i = 0; i < nexts.length; ++i) {
                int next = nexts[i];
                if (--inDegree[next] == 0) queue[tail++] = next;
            }
        }
        return idx == numCourses ? order : new int[0];
    }
}