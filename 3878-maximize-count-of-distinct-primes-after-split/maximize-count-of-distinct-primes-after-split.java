class Solution {
    static final int MAXV = 100000;

    public int[] maximumCount(int[] nums, int[][] queries) {
        int n = nums.length, m = n - 1;
        boolean[] isPrime = sieve(MAXV);
        HashMap<Integer, TreeSet<Integer>> pos = new HashMap<>();

        for(int i = 0; i < n; i++) {
            int v = nums[i];
            if(v <= MAXV && isPrime[v])
                pos.computeIfAbsent(v, k -> new TreeSet<>()).add(i);
        }

        int distinctPrimes = pos.size();
        SegTree st = new SegTree(Math.max(1, m));

        if(m > 0) {
            for(TreeSet<Integer> set : pos.values()) {
                if(set.size() >= 2)
                    st.add(set.first() + 1, set.last(), 1);
            }
        }

        int[] ans = new int[queries.length];

        for(int qi = 0; qi < queries.length; qi++) {
            int idx = queries[qi][0], val = queries[qi][1];
            int old = nums[idx];

            if(old <= MAXV && isPrime[old])
                distinctPrimes = removeIndex(pos, st, distinctPrimes, old, idx, m);

            nums[idx] = val;

            if(val <= MAXV && isPrime[val])
                distinctPrimes = addIndex(pos, st, distinctPrimes, val, idx, m);

            ans[qi] = distinctPrimes + (m > 0 ? st.maxAll() : 0);
        }

        return ans;
    }

    private int removeIndex(HashMap<Integer, TreeSet<Integer>> pos, SegTree st, int distinct, int p, int idx, int m) {
        TreeSet<Integer> set = pos.get(p);
        if(set == null) return distinct;

        if(m > 0 && set.size() >= 2)
            st.add(set.first() + 1, set.last(), -1);

        set.remove(idx);

        if(set.isEmpty()) {
            pos.remove(p);
            return distinct - 1;
        }

        if(m > 0 && set.size() >= 2)
            st.add(set.first() + 1, set.last(), 1);

        return distinct;
    }

    private int addIndex(HashMap<Integer, TreeSet<Integer>> pos, SegTree st, int distinct, int p, int idx, int m) {
        TreeSet<Integer> set = pos.get(p);

        if(set == null) {
            set = new TreeSet<>();
            pos.put(p, set);
            distinct++;
        }else if(m > 0 && set.size() >= 2)
            st.add(set.first() + 1, set.last(), -1);

        set.add(idx);

        if(m > 0 && set.size() >= 2)
            st.add(set.first() + 1, set.last(), 1);

        return distinct;
    }

    private boolean[] sieve(int n) {
        boolean[] prime = new boolean[n + 1];
        Arrays.fill(prime, true);
        prime[0] = false;
        prime[1] = false;

        for(int i = 2; (long)i * i <= n; i++) {
            if(prime[i]) {
                for(int j = i * i; j <= n; j += i)
                    prime[j] = false;
            }
        }

        return prime;
    }

    static class SegTree {
        int n;
        int[] mx, lz;

        SegTree(int n) {
            this.n = n;
            mx = new int[4 * n];
            lz = new int[4 * n];
        }

        void add(int L, int R, int delta) {
            if(L > R) return;
            L = Math.max(L, 1);
            R = Math.min(R, n);
            if(L > R) return;
            add(1, 1, n, L, R, delta);
        }

        int maxAll() {
            return mx[1];
        }

        private void add(int node, int nl, int nr, int ql, int qr, int delta) {
            if(ql <= nl && nr <= qr) {
                mx[node] += delta;
                lz[node] += delta;
                return;
            }

            push(node);
            int mid = (nl + nr) >>> 1;

            if(ql <= mid) add(node << 1, nl, mid, ql, qr, delta);
            if(qr > mid) add(node << 1 | 1, mid + 1, nr, ql, qr, delta);

            mx[node] = Math.max(mx[node << 1], mx[node << 1 | 1]);
        }

        private void push(int node) {
            if(lz[node] != 0) {
                int v = lz[node], left = node << 1, right = node << 1 | 1;
                mx[left] += v;
                lz[left] += v;
                mx[right] += v;
                lz[right] += v;
                lz[node] = 0;
            }
        }
    }
}