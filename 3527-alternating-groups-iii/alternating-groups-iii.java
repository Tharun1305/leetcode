class Solution {
    public List<Integer> numberOfAlternatingGroups(int[] colors, int[][] queries) {
        int n = colors.length;
        NumArray count = new NumArray(new int[n + 1]);
        NumArray sum = new NumArray(new int[n + 1]);
        TreeSet<Integer> set = new TreeSet<>();

        for(int i = 0; i < n; i++)
            if(colors[i] == colors[(i + 1) % n])
                add(i, n, set, count, sum);

        List<Integer> list = new ArrayList<>();

        for(int[] q : queries) {
            if(q[0] == 1) {
                int k = q[1];
                list.add(set.isEmpty() ? n : sum.sumRange(k, n) - (k - 1) * count.sumRange(k, n));
            }else if(colors[q[1]] != q[2]) {
                int i = q[1], v = q[2];
                colors[i] = v;

                int p = (i - 1 + n) % n;
                if(v == colors[p]) add(p, n, set, count, sum);
                else remove(p, n, set, count, sum);

                int next = (i + 1) % n;
                if(v == colors[next]) add(i, n, set, count, sum);
                else remove(i, n, set, count, sum);
            }
        }

        return list;
    }

    private void add(int x, int n, TreeSet<Integer> set, NumArray count, NumArray sum) {
        set.add(x);

        if(set.size() == 1) {
            count.update(n, 1);
            sum.update(n, n);
        }

        int prev = set.lower(x) == null ? set.last() : set.lower(x);
        int next = set.higher(x) == null ? set.first() : set.higher(x);

        count.update(set.size() == 2 ? n : (next - prev + n) % n, -1);
        sum.update(set.size() == 2 ? n : (next - prev + n) % n, set.size() == 2 ? -n : -(next - prev + n) % n);

        count.update((x - prev + n) % n, 1);
        sum.update((x - prev + n) % n, (x - prev + n) % n);

        count.update((next - x + n) % n, 1);
        sum.update((next - x + n) % n, (next - x + n) % n);
    }

    private void remove(int x, int n, TreeSet<Integer> set, NumArray count, NumArray sum) {
        if(set.size() == 1) {
            count.update(n, -1);
            sum.update(n, -n);
        }

        int prev = set.lower(x) == null ? set.last() : set.lower(x);
        int next = set.higher(x) == null ? set.first() : set.higher(x);

        count.update(set.size() == 2 ? n : (next - prev + n) % n, 1);
        sum.update(set.size() == 2 ? n : (next - prev + n) % n, set.size() == 2 ? n : (next - prev + n) % n);

        count.update((x - prev + n) % n, -1);
        sum.update((x - prev + n) % n, -(x - prev + n) % n);

        count.update((next - x + n) % n, -1);
        sum.update((next - x + n) % n, -(next - x + n) % n);

        set.remove(x);
    }

    class NumArray {
        int[] tree, nums;

        NumArray(int[] nums) {
            tree = new int[nums.length + 1];
            this.nums = nums;

            for(int i = 0; i < nums.length; i++)
                add(i + 1, nums[i]);
        }

        void update(int index, int val) {
            add(index + 1, val);
            nums[index] = val;
        }

        int sumRange(int left, int right) {
            return prefixSum(right + 1) - prefixSum(left);
        }

        private int lowBit(int x) {
            return x & -x;
        }

        private void add(int index, int val) {
            while(index < tree.length) {
                tree[index] += val;
                index += lowBit(index);
            }
        }

        private int prefixSum(int index) {
            int sum = 0;
            while(index > 0) {
                sum += tree[index];
                index -= lowBit(index);
            }
            return sum;
        }
    }
}