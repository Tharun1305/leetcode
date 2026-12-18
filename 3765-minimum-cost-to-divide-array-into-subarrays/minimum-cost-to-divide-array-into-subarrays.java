class Solution {
    private record Vec(long x,long y) {
        Vec sub(Vec b) { return new Vec(x-b.x,y-b.y); }
        long det(Vec b) { return x*b.y-y*b.x; }
        long dot(Vec b) { return x*b.x+y*b.y; }
    }
    public long minimumCost(int[] nums,int[] cost,int k) {
        int totalCost=0;
        for(int c:cost) totalCost+=c;
        Vec[] q=new Vec[nums.length+1];
        int n=0;
        q[n++]=new Vec(0,0);
        int sumNum=0,sumCost=0,j=0;
        for(int i=0;i<nums.length;++i) {
            sumNum+=nums[i];
            sumCost+=cost[i];
            Vec p=new Vec(-sumNum-k,1);
            while(j+1<n&&p.dot(q[j])>=p.dot(q[j+1])) ++j;
            p=new Vec(sumCost,p.dot(q[j])+(long)sumNum*sumCost+k*totalCost);
            while(n-j>1&&q[n-1].sub(q[n-2]).det(p.sub(q[n-1]))<=0) --n;
            q[n++]=p;
        }
        return q[n-1].y;
    }
}