class MajorityChecker {
    int[] arr;
    Map<Integer, List<Integer>> map = new HashMap<>();
    Random random = new Random();

    public MajorityChecker(int[] arr) {
        this.arr = arr;
        for (int i = 0; i < arr.length; ++i)
            map.computeIfAbsent(arr[i], k -> new ArrayList<>()).add(i);
    }

    public int query(int left, int right, int threshold) {
        for (int i = 0; i < 20; ++i) {
            int num = arr[left + random.nextInt(right - left + 1)];
            List<Integer> positions = map.get(num);
            int l = lowerBound(positions, left);
            int r = upperBound(positions, right);

            if (r - l >= threshold) return num;
        }
        return -1;
    }

    private int lowerBound(List<Integer> list, int target) {
        int l = 0, r = list.size();
        while (l < r) {
            int mid = l + (r - l) / 2;
            if (list.get(mid) < target) l = mid + 1;
            else r = mid;
        }
        return l;
    }

    private int upperBound(List<Integer> list, int target) {
        int l = 0, r = list.size();
        while (l < r) {
            int mid = l + (r - l) / 2;
            if (list.get(mid) <= target) l = mid + 1;
            else r = mid;
        }
        return l;
    }
}