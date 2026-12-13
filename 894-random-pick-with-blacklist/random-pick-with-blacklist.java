class Solution {
    private int m;
    private Map<Integer, Integer> map;
    private Random rand;

    public Solution(int n, int[] blacklist) {
        m = n - blacklist.length;
        map = new HashMap<>();
        rand = new Random();
        Set<Integer> blackSet = new HashSet<>();
        for (int b : blacklist) {
            if (b >= m) {
                blackSet.add(b);
            }
        }
        int last = n - 1;
        for (int b : blacklist) {
            if (b < m) {
                while (blackSet.contains(last)) {
                    --last;
                }
                map.put(b, last--);
            }
        }
    }

    public int pick() {
        int idx = rand.nextInt(m);
        return map.getOrDefault(idx, idx);
    }
}