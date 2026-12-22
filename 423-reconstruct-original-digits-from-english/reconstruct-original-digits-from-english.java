class Solution {
    public String originalDigits(String s) {
        int[] cnt=new int[26];
        for(int i=0;i<s.length();++i)++cnt[s.charAt(i)-'a'];
        int[] out=new int[10];
        out[0]=cnt['z'-'a'];
        out[2]=cnt['w'-'a'];
        out[4]=cnt['u'-'a'];
        out[6]=cnt['x'-'a'];
        out[8]=cnt['g'-'a'];
        out[3]=cnt['h'-'a']-out[8];
        out[5]=cnt['f'-'a']-out[4];
        out[7]=cnt['s'-'a']-out[6];
        out[9]=cnt['i'-'a']-out[5]-out[6]-out[8];
        out[1]=cnt['n'-'a']-out[7]-2*out[9];
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<10;++i){for(int j=0;j<out[i];++j)sb.append(i);}
        return sb.toString();
    }
}