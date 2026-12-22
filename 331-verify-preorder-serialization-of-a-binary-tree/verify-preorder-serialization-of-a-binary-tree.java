class Solution {
    public boolean isValidSerialization(String preorder) {
        int s=1;
        for(String x:preorder.split(",")){
            if(--s<0) return false;
            if(!x.equals("#")) s+=2;
        }
        return s==0;
    }
}