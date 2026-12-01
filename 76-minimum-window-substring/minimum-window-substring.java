class Solution {
    public String minWindow(String s,String t) {
        if(s.length()<t.length()) return "";

        Map<Character,Integer> m=new HashMap<>();

        for(char c:t.toCharArray())
            m.put(c,m.getOrDefault(c,0)+1);

        int rem=t.length(),st=0;
        int[] a={0,Integer.MAX_VALUE};

        for(int i=0;i<s.length();++i) {
            char c=s.charAt(i);

            if(m.getOrDefault(c,0)>0) --rem;
            m.put(c,m.getOrDefault(c,0)-1);

            if(rem==0) {
                while(true) {
                    char x=s.charAt(st);

                    if(m.containsKey(x) && m.get(x)==0)
                        break;

                    m.put(x,m.getOrDefault(x,0)+1);
                    ++st;
                }

                if(i-st<a[1]-a[0]) {
                    a[0]=st;
                    a[1]=i;
                }

                char x=s.charAt(st);
                m.put(x,m.get(x)+1);
                ++rem;
                ++st;
            }
        }

        return a[1]>=s.length()?"":s.substring(a[0],a[1]+1);
    }
}