class Solution {
    public int secondHighest(String s) {
       TreeSet<Integer> x=new TreeSet<>();
       for(char ch:s.toCharArray()){
        if(Character.isDigit(ch)) x.add(ch-'0');
       } 
       if (x.size() < 2) return -1;
        x.pollLast();
        return x.last();
    }
}