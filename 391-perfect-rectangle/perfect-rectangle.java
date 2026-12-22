class Solution {
    public boolean isRectangleCover(int[][] rectangles) {
        int x1=Integer.MAX_VALUE,y1=Integer.MAX_VALUE;
        int x2=Integer.MIN_VALUE,y2=Integer.MIN_VALUE;
        long area=0;
        Set<String> s=new HashSet<>();

        for(int[] r:rectangles){
            x1=Math.min(x1,r[0]);
            y1=Math.min(y1,r[1]);
            x2=Math.max(x2,r[2]);
            y2=Math.max(y2,r[3]);

            area+=(long)(r[2]-r[0])*(r[3]-r[1]);

            String[] p={
                r[0]+","+r[1],r[0]+","+r[3],
                r[2]+","+r[1],r[2]+","+r[3]
            };

            for(String v:p){
                if(!s.add(v)) s.remove(v);
            }
        }

        long total=(long)(x2-x1)*(y2-y1);
        if(area!=total||s.size()!=4) return false;

        return s.contains(x1+","+y1)
            &&s.contains(x1+","+y2)
            &&s.contains(x2+","+y1)
            &&s.contains(x2+","+y2);
    }
}