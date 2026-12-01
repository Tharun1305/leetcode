class Solution {
    public int score(String[] cards,char x) {
        int[] a=new int[26],b=new int[26];
        int am=0,bm=0,ac=0,bc=0,xx=0,ans=0;

        for(String s:cards) {
            char c=s.charAt(0),d=s.charAt(1);
            if(c==x&&d==x) ++xx;
            else if(c==x) {
                ++a[d-'a'];
                am=Math.max(am,a[d-'a']);
                ++ac;
            } else if(d==x) {
                ++b[c-'a'];
                bm=Math.max(bm,b[c-'a']);
                ++bc;
            }
        }

        int u=0,v=0;
        if(am>ac-am) {
            ans+=ac-am;
            u=am-(ac-am);
        } else {
            ans+=ac/2;
            u=ac%2;
        }

        if(bm>bc-bm) {
            ans+=bc-bm;
            v=bm-(bc-bm);
        } else {
            ans+=bc/2;
            v=bc%2;
        }

        int e=0,t=Math.min(u,xx);
        e+=t;
        xx-=t;

        t=Math.min(v,xx);
        e+=t;
        xx-=t;

        ans=Math.min(ans*2,ans+xx/2);
        return ans+e;
    }
}