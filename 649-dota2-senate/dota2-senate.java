class Solution {
    public String predictPartyVictory(String senate) {
        int n = senate.length();
        Queue<Integer> rQueue = new LinkedList<>();
        Queue<Integer> dQueue = new LinkedList<>();
        for (int i = 0; i < n; ++i) {
            if (senate.charAt(i) == 'R') rQueue.offer(i);
            else dQueue.offer(i);
        }
        while (!rQueue.isEmpty() && !dQueue.isEmpty()) {
            int rIdx = rQueue.poll();
            int dIdx = dQueue.poll();
            if (rIdx < dIdx) rQueue.offer(rIdx + n);
            else dQueue.offer(dIdx + n);
        }
        return rQueue.isEmpty() ? "Dire" : "Radiant";
    }
}