class Solution {
    public boolean isAdditiveNumber(String num) {
        int n=num.length();
        for(int i=1;i<=n/2;i++) {
            if(i>1&&num.charAt(0)=='0') break;
            for(int j=i+1;j<n;j++) {
                if(j-i>1&&num.charAt(i)=='0') break;
                if(Math.max(i,j-i)>n-j) continue;
                if(check(num,0,i,j)) return true;
            }
        }
        return false;
    }

    boolean check(String s,int i,int j,int k) {
        while(k<s.length()) {
            String a=s.substring(i,j),b=s.substring(j,k);
            String c=new java.math.BigInteger(a).add(new java.math.BigInteger(b)).toString();
            if(!s.startsWith(c,k)) return false;
            i=j;
            j=k;
            k+=c.length();
        }
        return true;
    }
}