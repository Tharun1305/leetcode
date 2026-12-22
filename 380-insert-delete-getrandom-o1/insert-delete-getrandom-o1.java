class RandomizedSet {
    List<Integer> a=new ArrayList<>();
    Map<Integer,Integer> m=new HashMap<>();
    Random r=new Random();

    public RandomizedSet() {}

    public boolean insert(int val) {
        if(m.containsKey(val)) return false;
        m.put(val,a.size());
        a.add(val);
        return true;
    }

    public boolean remove(int val) {
        if(!m.containsKey(val)) return false;
        int i=m.remove(val),x=a.get(a.size()-1);
        a.set(i,x);
        m.put(x,i);
        a.remove(a.size()-1);
        if(x==val) m.remove(x);
        return true;
    }

    public int getRandom() {
        return a.get(r.nextInt(a.size()));
    }
}