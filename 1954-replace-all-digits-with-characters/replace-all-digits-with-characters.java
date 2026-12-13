class Solution {
    public String replaceDigits(String s) {
        char[] c= s.toCharArray();
        int i=1;
        while(i<s.length()){
            char x =c[i-1];
            int xx = c[i]-'0';
            c[i] = (char)(x+xx);
            i=i+2;
                    }
         return new String(c);
    }
}