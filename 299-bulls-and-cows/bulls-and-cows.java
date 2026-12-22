class Solution {
    public String getHint(String secret,String guess) {
        int[] a=new int[10];
        int b=0,c=0;
        for(int i=0;i<secret.length();i++) {
            if(secret.charAt(i)==guess.charAt(i)) ++b;
            else {
                if(a[secret.charAt(i)-'0']<0) ++c;
                if(a[guess.charAt(i)-'0']>0) ++c;
                ++a[secret.charAt(i)-'0'];
                --a[guess.charAt(i)-'0'];
            }
        }
        return b+"A"+c+"B";
    }
}