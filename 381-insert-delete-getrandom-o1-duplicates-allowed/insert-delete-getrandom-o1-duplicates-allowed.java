class RandomizedCollection {
    List<Integer> a=new ArrayList<>();
    Map<Integer,Set<Integer>> m=new HashMap<>();
    Random r=new Random();

    public RandomizedCollection() {}

    public boolean insert(int val) {
        boolean b=!m.containsKey(val);
        m.computeIfAbsent(val,k->new HashSet<>()).add(a.size());
        a.add(val);
        return b;
    }

    public boolean remove(int val) {
        if(!m.containsKey(val)) return false;
        int i=m.get(val).iterator().next(),x=a.get(a.size()-1);
        m.get(val).remove(i);
        if(i<a.size()-1) {
            m.get(x).remove(a.size()-1);
            m.get(x).add(i);
            a.set(i,x);
        }
        a.remove(a.size()-1);
        if(m.get(val).isEmpty()) m.remove(val);
        return true;
    }

    public int getRandom() {
        return a.get(r.nextInt(a.size()));
    }
}