
class RandomizedCollection {
    List<Integer> list;
    Map<Integer,Set<Integer>> map;
    Random random;

    public RandomizedCollection() {
        list=new ArrayList<>();
        map=new HashMap<>();
        random=new Random();
    }

    public boolean insert(int val) {
        boolean res=!map.containsKey(val);
        map.computeIfAbsent(val,k->new HashSet<>()).add(list.size());
        list.add(val);
        return res;
    }

    public boolean remove(int val) {
        if(!map.containsKey(val)) return false;
        int idx=map.get(val).iterator().next();
        int last=list.size()-1,lastVal=list.get(last);
        map.get(val).remove(idx);
        map.get(lastVal).remove(last);
        if(idx!=last) {
            list.set(idx,lastVal);
            map.get(lastVal).add(idx);
        }
        list.remove(last);
        if(map.get(val).isEmpty()) map.remove(val);
        return true;
    }

    public int getRandom() {
        return list.get(random.nextInt(list.size()));
    }
}
