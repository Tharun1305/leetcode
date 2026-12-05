class Solution {
    static class CustomHash {
        static long splitmix64(long x) {
            x += 0x9e3779b97f4a7c15L;
            x = (x ^ (x >>> 30)) * 0xbf58476d1ce4e5b9L;
            x = (x ^ (x >>> 27)) * 0x94d049bb133111ebL;
            return x ^ (x >>> 31);
        }
    }

    public int countStaircase(int[] nums) {
        int n = nums.length, ans = 0;
        HashMap<Integer, ArrayList<Integer>> mp = new HashMap<>();

        for(int l = n - 1; l >= 0; l--) {
            mp.computeIfAbsent(nums[l], k -> new ArrayList<>()).add(l);

            for(int r = l, L = -1, R = n, D = 0; r < R && L <= R; r++) {
                int x = nums[r];
                ArrayList<Integer> a = mp.get(x);

                if(a.get(a.size() - 1) == r) {
                    D++;
                    int sz = a.size();
                    if(sz < D) break;
                    if(sz - D - 1 >= 0)
                        R = Math.min(R, a.get(sz - D - 1));
                    L = Math.max(L, a.get(sz - D));
                }

                if(L <= r) ans++;
            }
        }

        return ans;
    }
}