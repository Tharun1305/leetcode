class Solution {
    public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        int n1 = nums1.length, n2 = nums2.length;
        int limit = n1 < k ? n1 : k;
        int[][] minHeap = new int[limit + 1][2];
        int heapSize = 0;

        for (int i = 0; i < limit; ++i) {
            push(minHeap, ++heapSize, i, 0, nums1, nums2);
        }

        List<List<Integer>> res = new ArrayList<>(k);
        while (k-- > 0 && heapSize > 0) {
            int[] top = pop(minHeap, heapSize--, nums1, nums2);
            int i = top[0], j = top[1];

            List<Integer> pair = new ArrayList<>(2);
            pair.add(nums1[i]);
            pair.add(nums2[j]);
            res.add(pair);

            if (j + 1 < n2) push(minHeap, ++heapSize, i, j + 1, nums1, nums2);
        }
        return res;
    }

    private void push(int[][] heap, int idx, int i, int j, int[] nums1, int[] nums2) {
        heap[idx][0] = i;
        heap[idx][1] = j;
        long sum = (long) nums1[i] + nums2[j];
        while (idx > 1) {
            int parent = idx >> 1;
            long pSum = (long) nums1[heap[parent][0]] + nums2[heap[parent][1]];
            if (pSum <= sum) break;
            int ti = heap[parent][0], tj = heap[parent][1];
            heap[parent][0] = heap[idx][0];
            heap[parent][1] = heap[idx][1];
            heap[idx][0] = ti;
            heap[idx][1] = tj;
            idx = parent;
        }
    }

    private int[] pop(int[][] heap, int size, int[] nums1, int[] nums2) {
        int[] top = new int[]{heap[1][0], heap[1][1]};
        heap[1][0] = heap[size][0];
        heap[1][1] = heap[size][1];
        int idx = 1;
        int last = size - 1;
        long sum = (long) nums1[heap[1][0]] + nums2[heap[1][1]];
        while ((idx << 1) <= last) {
            int child = idx << 1;
            long cSum = (long) nums1[heap[child][0]] + nums2[heap[child][1]];
            if (child + 1 <= last) {
                long rSum = (long) nums1[heap[child + 1][0]] + nums2[heap[child + 1][1]];
                if (rSum < cSum) {
                    ++child;
                    cSum = rSum;
                }
            }
            if (sum <= cSum) break;
            int ti = heap[idx][0], tj = heap[idx][1];
            heap[idx][0] = heap[child][0];
            heap[idx][1] = heap[child][1];
            heap[child][0] = ti;
            heap[child][1] = tj;
            idx = child;
        }
        return top;
    }
}