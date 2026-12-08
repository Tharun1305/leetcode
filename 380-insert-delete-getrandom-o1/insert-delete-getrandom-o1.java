class RandomizedSet {
    private java.util.List<Integer> list;
    private java.util.Map<Integer, Integer> map;
    private java.util.Random rand;

    public RandomizedSet() {
        list = new java.util.ArrayList<>();
        map = new java.util.HashMap<>();
        rand = new java.util.Random();
    }

    public boolean insert(int val) {
        if (map.containsKey(val)) return false;
        map.put(val, list.size());
        list.add(val);
        return true;
    }

    public boolean remove(int val) {
        if (!map.containsKey(val)) return false;
        int idx = map.get(val);
        int lastVal = list.get(list.size() - 1);
        list.set(idx, lastVal);
        map.put(lastVal, idx);
        list.remove(list.size() - 1);
        map.remove(val);
        return true;
    }

    public int getRandom() {
        return list.get(rand.nextInt(list.size()));
    }
}