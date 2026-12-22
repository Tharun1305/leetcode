class Solution {
    public List<String> findRepeatedDnaSequences(String s) {
        Set<String> a=new HashSet<>(),b=new HashSet<>();
        for(int i=0;i+10<=s.length();++i) {
            String t=s.substring(i,i+10);
            if(!b.add(t)) a.add(t);
        }
        return new ArrayList<>(a);
    }
}