
class BookMyShow {
    private long[] sum;
    private int[] max;
    private int n, m;

    public BookMyShow(int n, int m) {
        this.n = n;
        this.m = m;
        sum = new long[4 * n];
        max = new int[4 * n];
        build(1, 0, n - 1);
    }

    private void build(int node, int l, int r) {
        sum[node] = (long)(r - l + 1) * m;
        max[node] = m;
        if(l == r) return;
        int mid = (l + r) / 2;
        build(node * 2, l, mid);
        build(node * 2 + 1, mid + 1, r);
    }

    private int find(int node, int l, int r, int k, int limit) {
        if(l > limit || max[node] < k) return -1;
        if(l == r) return l;
        int mid = (l + r) / 2;
        int x = find(node * 2, l, mid, k, limit);
        if(x != -1) return x;
        return find(node * 2 + 1, mid + 1, r, k, limit);
    }

    private void update(int node, int l, int r, int idx, int val) {
        if(l == r) {
            sum[node] = val;
            max[node] = val;
            return;
        }
        int mid = (l + r) / 2;
        if(idx <= mid) update(node * 2, l, mid, idx, val);
        else update(node * 2 + 1, mid + 1, r, idx, val);
        sum[node] = sum[node * 2] + sum[node * 2 + 1];
        max[node] = Math.max(max[node * 2], max[node * 2 + 1]);
    }

    private int get(int node, int l, int r, int idx) {
        if(l == r) return max[node];
        int mid = (l + r) / 2;
        if(idx <= mid) return get(node * 2, l, mid, idx);
        return get(node * 2 + 1, mid + 1, r, idx);
    }

    private long query(int node, int l, int r, int limit) {
        if(l > limit) return 0;
        if(r <= limit) return sum[node];
        int mid = (l + r) / 2;
        return query(node * 2, l, mid, limit) +
               query(node * 2 + 1, mid + 1, r, limit);
    }

    private long take(int node, int l, int r, int limit, long k) {
        if(l > limit || k == 0) return k;
        if(l == r) {
            long used = Math.min(k, sum[node]);
            sum[node] -= used;
            max[node] = (int)sum[node];
            return k - used;
        }
        int mid = (l + r) / 2;
        k = take(node * 2, l, mid, limit, k);
        if(k > 0) k = take(node * 2 + 1, mid + 1, r, limit, k);
        sum[node] = sum[node * 2] + sum[node * 2 + 1];
        max[node] = Math.max(max[node * 2], max[node * 2 + 1]);
        return k;
    }

    public int[] gather(int k, int maxRow) {
        int row = find(1, 0, n - 1, k, maxRow);
        if(row == -1) return new int[]{};
        int start = m - get(1, 0, n - 1, row);
        update(1, 0, n - 1, row, get(1, 0, n - 1, row) - k);
        return new int[]{row, start};
    }

    public boolean scatter(int k, int maxRow) {
        if(query(1, 0, n - 1, maxRow) < k) return false;
        take(1, 0, n - 1, maxRow, k);
        return true;
    }
}
