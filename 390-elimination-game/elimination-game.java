class Solution {
    public int lastRemaining(int n) {
        int h=1,d=1;
        boolean left=true;
        while(n>1){
            if(left||n%2==1) h+=d;
            n/=2;
            d*=2;
            left=!left;
        }
        return h;
    }
}