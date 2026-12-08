class Solution {
    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
        int n = profits.length;
        long[] projects = new long[n];
        for (int i = 0; i < n; ++i) projects[i] = ((long) capital[i] << 32) | (profits[i] & 0xffffffffL);
        sort(projects, 0, n - 1);

        int[] maxHeap = new int[n + 1];
        int heapSize = 0;
        int idx = 0;

        for (int step = 0; step < k; ++step) {
            while (idx < n && (int) (projects[idx] >>> 32) <= w) {
                push(maxHeap, ++heapSize, (int) projects[idx++]);
            }
            if (heapSize == 0) break;
            w += pop(maxHeap, heapSize--);
        }
        return w;
    }

    private void push(int[] heap, int idx, int val) {
        heap[idx] = val;
        while (idx > 1) {
            int parent = idx >> 1;
            if (heap[parent] >= heap[idx]) break;
            int tmp = heap[parent];
            heap[parent] = heap[idx];
            heap[idx] = tmp;
            idx = parent;
        }
    }

    private int pop(int[] heap, int size) {
        int top = heap[1];
        heap[1] = heap[size];
        int idx = 1;
        int last = size - 1;
        while ((idx << 1) <= last) {
            int child = idx << 1;
            if (child + 1 <= last && heap[child + 1] > heap[child]) ++child;
            if (heap[idx] >= heap[child]) break;
            int tmp = heap[idx];
            heap[idx] = heap[child];
            heap[child] = tmp;
            idx = child;
        }
        return top;
    }

    private void sort(long[] arr, int left, int right) {
        if (left >= right) return;
        long pivot = arr[(left + right) >>> 1];
        int i = left, j = right;
        while (i <= j) {
            while (arr[i] < pivot) ++i;
            while (arr[j] > pivot) --j;
            if (i <= j) {
                long tmp = arr[i];
                arr[i++] = arr[j];
                arr[j--] = tmp;
            }
        }
        if (left < j) sort(arr, left, j);
        if (i < right) sort(arr, i, right);
    }
}