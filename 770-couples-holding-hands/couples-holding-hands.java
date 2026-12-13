class Solution {
    public int minSwapsCouples(int[] row) {
        int n = row.length;
        int[] pos = new int[n];
        for (int i = 0; i < n; i++) {
            pos[row[i]] = i;
        }
        int swaps = 0;
        for (int i = 0; i < n; i += 2) {
            int first = row[i];
            int partner = first ^ 1;
            int next = row[i + 1];
            if (next != partner) {
                swaps++;
                int partnerIdx = pos[partner];
                row[i + 1] = partner;
                row[partnerIdx] = next;
                pos[partner] = i + 1;
                pos[next] = partnerIdx;
            }
        }
        return swaps;
    }
}