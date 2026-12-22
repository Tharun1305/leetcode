class Solution {
    public int findMinStep(String board,String hand) {
        char[] h=hand.toCharArray();
        java.util.Arrays.sort(h);
        String sortedHand=new String(h);
        java.util.Queue<String[]> q=new java.util.ArrayDeque<>();
        java.util.Set<String> seen=new java.util.HashSet<>();
        String initKey=board+"#"+sortedHand;
        q.offer(new String[]{board,sortedHand,"0"});
        seen.add(initKey);
        while(!q.isEmpty()){
            String[] cur=q.poll();
            String b=cur[0],hd=cur[1];
            int step=Integer.parseInt(cur[2]);
            int bl=b.length(),hl=hd.length();
            for(int i=0;i<=bl;++i){
                for(int j=0;j<hl;++j){
                    if(j>0&&hd.charAt(j)==hd.charAt(j-1))continue;
                    if(i>0&&b.charAt(i-1)==hd.charAt(j))continue;
                    boolean pick=false;
                    if(i<bl&&b.charAt(i)==hd.charAt(j))pick=true;
                    if(i>0&&i<bl&&b.charAt(i-1)==b.charAt(i)&&b.charAt(i)!=hd.charAt(j))pick=true;
                    if(pick){
                        String nb=reduce(b.substring(0,i)+hd.charAt(j)+b.substring(i));
                        if(nb.isEmpty())return step+1;
                        String nh=hd.substring(0,j)+hd.substring(j+1);
                        String key=nb+"#"+nh;
                        if(seen.add(key))q.offer(new String[]{nb,nh,Integer.toString(step+1)});
                    }
                }
            }
        }
        return -1;
    }
    String reduce(String s){
        int n=s.length();
        for(int i=0,j=0;i<=n;++i){
            if(i<n&&s.charAt(i)==s.charAt(j))continue;
            if(i-j>=3)return reduce(s.substring(0,j)+s.substring(i));
            j=i;
        }
        return s;
    }
}