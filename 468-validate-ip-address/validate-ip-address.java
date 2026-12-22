class Solution {
    public String validIPAddress(String queryIP) {
        if(queryIP.indexOf('.')>=0)return isIPv4(queryIP)?"IPv4":"Neither";
        if(queryIP.indexOf(':')>=0)return isIPv6(queryIP)?"IPv6":"Neither";
        return "Neither";
    }
    boolean isIPv4(String s){
        int n=s.length(),start=0,parts=0;
        for(int i=0;i<=n;++i){
            if(i==n||s.charAt(i)=='.'){
                int len=i-start;
                if(len==0||len>3)return false;
                if(len>1&&s.charAt(start)=='0')return false;
                int val=0;
                for(int j=start;j<i;++j){
                    char c=s.charAt(j);
                    if(c<'0'||c>'9')return false;
                    val=val*10+(c-'0');
                }
                if(val>255)return false;
                ++parts;
                start=i+1;
            }
        }
        return parts==4;
    }
    boolean isIPv6(String s){
        int n=s.length(),start=0,parts=0;
        for(int i=0;i<=n;++i){
            if(i==n||s.charAt(i)==':'){
                int len=i-start;
                if(len==0||len>4)return false;
                for(int j=start;j<i;++j){
                    char c=s.charAt(j);
                    boolean ok=(c>='0'&&c<='9')||(c>='a'&&c<='f')||(c>='A'&&c<='F');
                    if(!ok)return false;
                }
                ++parts;
                start=i+1;
            }
        }
        return parts==8;
    }
}