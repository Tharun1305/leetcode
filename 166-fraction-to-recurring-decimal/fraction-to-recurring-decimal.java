class Solution {
    public String fractionToDecimal(int numerator,int denominator) {
        if(numerator==0) return "0";
        StringBuilder s=new StringBuilder();
        if((numerator<0)^(denominator<0)) s.append("-");
        long a=Math.abs((long)numerator),b=Math.abs((long)denominator);
        s.append(a/b);
        long r=a%b;
        if(r==0) return s.toString();
        s.append(".");
        Map<Long,Integer> m=new HashMap<>();
        while(r!=0) {
            if(m.containsKey(r)) {
                s.insert(m.get(r),"(");
                s.append(")");
                break;
            }
            m.put(r,s.length());
            r*=10;
            s.append(r/b);
            r%=b;
        }
        return s.toString();
    }
}