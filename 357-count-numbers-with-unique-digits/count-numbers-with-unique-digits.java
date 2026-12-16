class Solution {
    public int countNumbersWithUniqueDigits(int n) {
        if(n==0) return 1;
        int r=10,c=9;
        for(int i=2;i<=Math.min(n,10);++i) {
            c*=11-i;
            r+=c;
        }
        return r;
    }
}