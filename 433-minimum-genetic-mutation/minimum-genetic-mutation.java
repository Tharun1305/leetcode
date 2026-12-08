class Solution {
    public int minMutation(String startGene, String endGene, String[] bank) {
        if (startGene.equals(endGene)) return 0;
        int n = bank.length;
        if (n == 0) return -1;
        int endIdx = -1;
        for (int i = 0; i < n; ++i) {
            if (bank[i].equals(endGene)) endIdx = i;
        }
        if (endIdx == -1) return -1;
        boolean[] visited = new boolean[n];
        int[] queue = new int[n];
        int head = 0, tail = 0;
        int steps = 0;
        for (int i = 0; i < n; ++i) {
            if (!visited[i] && isOneDiff(startGene, bank[i])) {
                if (i == endIdx) return 1;
                visited[i] = true;
                queue[tail++] = i;
            }
        }
        steps = 1;
        while (head < tail) {
            ++steps;
            int size = tail;
            for (int k = head; k < size; ++k) {
                String curr = bank[queue[head++]];
                for (int i = 0; i < n; ++i) {
                    if (!visited[i] && isOneDiff(curr, bank[i])) {
                        if (i == endIdx) return steps;
                        visited[i] = true;
                        queue[tail++] = i;
                    }
                }
            }
        }
        return -1;
    }

    private boolean isOneDiff(String a, String b) {
        int diff = 0;
        for (int i = 0; i < 8; ++i) {
            if (a.charAt(i) != b.charAt(i) && ++diff > 1) return false;
        }
        return diff == 1;
    }
}