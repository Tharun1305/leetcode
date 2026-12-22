class Solution {
    public int lengthLongestPath(String input) {
        int[] a=new int[input.length()+1];
        int ans=0;
        for(String s:input.split("\n")){
            int d=s.lastIndexOf('\t')+1;
            int l=s.length()-d;
            if(s.contains(".")) ans=Math.max(ans,a[d]+l);
            else a[d+1]=a[d]+l+1;
        }
        return ans;
    }
}