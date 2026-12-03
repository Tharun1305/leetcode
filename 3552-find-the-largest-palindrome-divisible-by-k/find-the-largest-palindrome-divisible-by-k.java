class Solution {
    public String largestPalindrome(int n,int k) {
        switch(k) {
            case 1:
            case 3:
            case 9:
                return "9".repeat(n);
            case 2:
                return n<=2?"8".repeat(n):"8"+"9".repeat(n-2)+"8";
            case 4:
                return n<=4?"8".repeat(n):"88"+"9".repeat(n-4)+"88";
            case 5:
                return n<=2?"5".repeat(n):"5"+"9".repeat(n-2)+"5";
            case 6:
                if(n<=2) return "6".repeat(n);
                int l=n/2-1;
                if((n&1)==1)
                    return "8"+"9".repeat(l)+"8"+"9".repeat(l)+"8";
                return "8"+"9".repeat(l-1)+"77"+"9".repeat(l-1)+"8";
            case 8:
                return n<=6?"8".repeat(n):"888"+"9".repeat(n-6)+"888";
            default:
                String[] a={"","7","77","959","9779","99799","999999","9994999","99944999","999969999","9999449999","99999499999"};
                int q=n/12,r=n%12;
                return "999999".repeat(q)+a[r]+"999999".repeat(q);
        }
    }
}