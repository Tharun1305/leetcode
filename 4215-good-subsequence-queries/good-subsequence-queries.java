class Solution {
    static int M = 200000;
    static int[] s;
    static ArrayList<Integer> p = new ArrayList<>();

    static void b() {
        if(s != null) return;

        s = new int[M + 1];

        int i = 0;
        while(i <= M) {
            s[i] = i;
            i++;
        }

        i = 2;
        while(i * i <= M) {
            if(s[i] == i) {
                int j = i * i;
                while(j <= M) {
                    if(s[j] == j) s[j] = i;
                    j += i;
                }
            }
            i++;
        }

        i = 2;
        while(i <= M) {
            if(s[i] == i) p.add(i);
            i++;
        }
    }

    static int[] f(int x) {
        if(x <= 1) return new int[0];

        int[] t = new int[20];
        int z = 0;

        while(x > 1) {
            int y = s[x];
            t[z++] = y;
            while(x % y == 0) x /= y;
        }

        return Arrays.copyOf(t, z);
    }

    static int g(int a, int b) {
        while(b != 0) {
            int t = a % b;
            a = b;
            b = t;
        }
        return a;
    }

    public int countGoodSubseq(int[] n, int k, int[][] q) {
        b();

        int l = n.length;
        int[] a = new int[l];

        int z = 1;
        while(z < l) z <<= 1;

        int[] t = new int[2 * z];
        int c = 0;

        int i = 0;
        while(i < l) {
            a[i] = n[i] % k == 0 ? n[i] / k : 0;
            if(a[i] != 0) c++;
            i++;
        }

        i = 0;
        while(i < l) {
            t[z + i] = a[i];
            i++;
        }

        i = l;
        while(i < z) {
            t[z + i] = 0;
            i++;
        }

        i = z - 1;
        while(i >= 1) {
            t[i] = g(t[2 * i], t[2 * i + 1]);
            i--;
        }

        int[] d = new int[M + 1], x = new int[M + 1];

        i = 0;
        while(i < l) {
            if(a[i] != 0) {
                int[] r = f(a[i]);
                int j = 0;
                while(j < r.length) {
                    int u = r[j++];
                    d[u]++;
                    x[u] ^= i;
                }
            }
            i++;
        }

        int v = 0;
        i = 0;
        while(i < l) v ^= i++;

        int[] bb = new int[l];
        int h = l;

        int j = 0;
        while(j < p.size()) {
            int u = p.get(j++);
            if(d[u] == l - 1) {
                int m = v ^ x[u];
                if(bb[m] == 0) h--;
                bb[m]++;
            }
        }

        int r = 0;
        i = 0;

        while(i < q.length) {
            int idx = q[i][0], val = q[i][1];
            int o = a[idx], nw = val % k == 0 ? val / k : 0;

            int[] of = f(o), nf = f(nw);
            HashSet<Integer> s1 = new HashSet<>();

            int j1 = 0;
            while(j1 < of.length) s1.add(of[j1++]);
            j1 = 0;
            while(j1 < nf.length) s1.add(nf[j1++]);

            for(int u : s1) {
                if(d[u] == l - 1) {
                    int m = v ^ x[u];
                    if(--bb[m] == 0) h++;
                }
            }

            int j2 = 0;
            while(j2 < of.length) {
                int u = of[j2++];
                d[u]--;
                x[u] ^= idx;
            }

            j2 = 0;
            while(j2 < nf.length) {
                int u = nf[j2++];
                d[u]++;
                x[u] ^= idx;
            }

            if(o == 0 && nw != 0) c++;
            if(o != 0 && nw == 0) c--;

            a[idx] = nw;

            int pos = z + idx;
            t[pos] = nw;
            pos >>= 1;

            while(pos >= 1) {
                t[pos] = g(t[2 * pos], t[2 * pos + 1]);
                pos >>= 1;
            }

            for(int u : s1) {
                if(d[u] == l - 1) {
                    int m = v ^ x[u];
                    if(bb[m] == 0) h--;
                    bb[m]++;
                }
            }

            boolean ok = false;
            int gg = t[1];

            if(gg == 1) {
                if(c < l || h > 0) ok = true;
            }

            if(ok) r++;
            i++;
        }

        return r;
    }
}