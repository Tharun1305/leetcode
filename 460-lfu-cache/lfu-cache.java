
class LFUCache {
    int capacity,minFreq;
    Map<Integer,Integer> keyToVal,keyToFreq;
    Map<Integer,LinkedHashSet<Integer>> freqToLRUKeys;

    public LFUCache(int capacity) {
        this.capacity=capacity;
        minFreq=0;
        keyToVal=new HashMap<>();
        keyToFreq=new HashMap<>();
        freqToLRUKeys=new HashMap<>();
    }

    public int get(int key) {
        if(!keyToVal.containsKey(key)) return -1;
        int freq=keyToFreq.get(key);
        LinkedHashSet<Integer> set=freqToLRUKeys.get(freq);
        set.remove(key);
        if(freq==minFreq&&set.isEmpty()) {
            freqToLRUKeys.remove(freq);
            ++minFreq;
        }
        putFreq(key,freq+1);
        return keyToVal.get(key);
    }

    public void put(int key,int value) {
        if(capacity==0) return;
        if(keyToVal.containsKey(key)) {
            keyToVal.put(key,value);
            get(key);
            return;
        }
        if(keyToVal.size()==capacity) {
            LinkedHashSet<Integer> set=freqToLRUKeys.get(minFreq);
            int evict=set.iterator().next();
            set.remove(evict);
            if(set.isEmpty()) freqToLRUKeys.remove(minFreq);
            keyToVal.remove(evict);
            keyToFreq.remove(evict);
        }
        minFreq=1;
        putFreq(key,1);
        keyToVal.put(key,value);
    }

    private void putFreq(int key,int freq) {
        keyToFreq.put(key,freq);
        freqToLRUKeys.computeIfAbsent(freq,k->new LinkedHashSet<>()).add(key);
    }
}
