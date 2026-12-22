class Solution {
    public int strongPasswordChecker(String password) {
        int n=password.length();
        boolean low=false,up=false,dig=false;
        for(int i=0;i<n;++i){
            char c=password.charAt(i);
            if(c>='a'&&c<='z')low=true;
            else if(c>='A'&&c<='Z')up=true;
            else if(c>='0'&&c<='9')dig=true;
        }
        int miss=(low?0:1)+(up?0:1)+(dig?0:1);
        if(n<6)return Math.max(miss,6-n);
        int rep=0,one=0,two=0;
        for(int i=2;i<n;){
            if(password.charAt(i)==password.charAt(i-1)&&password.charAt(i-1)==password.charAt(i-2)){
                int len=2;
                while(i<n&&password.charAt(i)==password.charAt(i-1)){++len;++i;}
                rep+=len/3;
                if(len%3==0)++one;
                else if(len%3==1)++two;
            }else ++i;
        }
        if(n<=20)return Math.max(miss,rep);
        int del=n-20;
        rep-=Math.min(del,one);
        rep-=Math.min(Math.max(del-one,0),two*2)/2;
        rep-=Math.max(del-one-two*2,0)/3;
        return del+Math.max(miss,rep);
    }
}