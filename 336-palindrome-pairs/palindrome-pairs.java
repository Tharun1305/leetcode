class Solution {
    public List<List<Integer>> palindromePairs(String[] words) {
        Map<String,Integer> m=new HashMap<>();
        List<List<Integer>> r=new ArrayList<>();
        for(int i=0;i<words.length;i++) m.put(words[i],i);
        for(int i=0;i<words.length;i++){
            String s=words[i];
            for(int j=0;j<=s.length();j++){
                String a=s.substring(0,j),b=s.substring(j);
                if(isPal(a)){
                    String t=new StringBuilder(b).reverse().toString();
                    if(m.containsKey(t)&&m.get(t)!=i) r.add(Arrays.asList(m.get(t),i));
                }
                if(j<s.length()&&isPal(b)){
                    String t=new StringBuilder(a).reverse().toString();
                    if(m.containsKey(t)&&m.get(t)!=i) r.add(Arrays.asList(i,m.get(t)));
                }
            }
        }
        return r;
    }
    boolean isPal(String s){
        int i=0,j=s.length()-1;
        while(i<j) if(s.charAt(i++)!=s.charAt(j--)) return false;
        return true;
    }
}