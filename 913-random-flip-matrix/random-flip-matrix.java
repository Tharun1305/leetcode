class Solution {
    int m,n,total;
    java.util.HashMap<Integer,Integer> map=new java.util.HashMap<>();
    java.util.Random rng=new java.util.Random();
    public Solution(int m,int n) {
        this.m=m;this.n=n;total=m*n;
    }
    public int[] flip() {
        int r=rng.nextInt(total--);
        int idx=map.getOrDefault(r,r);
        map.put(r,map.getOrDefault(total,total));
        return new int[]{idx/n,idx%n};
    }
    public void reset() {
        map.clear();total=m*n;
    }
}