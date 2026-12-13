class RangeModule {
    private TreeMap<Integer, Integer> intervals;

    public RangeModule() {
        intervals = new TreeMap<>();
    }

    public void addRange(int left, int right) {
        Integer start = intervals.floorKey(left);
        if (start != null && intervals.get(start) >= left) {
            left = start;
        }
        Integer end = intervals.floorKey(right);
        if (end != null && intervals.get(end) > right) {
            right = intervals.get(end);
        }
        intervals.subMap(left, right).clear();
        intervals.put(left, right);
    }

    public boolean queryRange(int left, int right) {
        Integer start = intervals.floorKey(left);
        return start != null && intervals.get(start) >= right;
    }

    public void removeRange(int left, int right) {
        Integer start = intervals.floorKey(left);
        if (start != null && intervals.get(start) > left) {
            int oldRight = intervals.get(start);
            intervals.put(start, left);
            if (oldRight > right) {
                intervals.put(right, oldRight);
                return;
            }
        }
        Integer end = intervals.floorKey(right);
        if (end != null && intervals.get(end) > right) {
            intervals.put(right, intervals.get(end));
        }
        intervals.subMap(left, right).clear();
    }
}