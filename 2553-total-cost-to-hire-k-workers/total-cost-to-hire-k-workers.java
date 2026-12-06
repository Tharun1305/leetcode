class Solution {
    public long totalCost(int[] costs,int k,int candidates){
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->a[0]!=b[0]?Integer.compare(a[0],b[0]):Integer.compare(a[1],b[1]));
        int n=costs.length;
        int left=0,right=n-1;
        for(int i=0;i<candidates&&left<=right;++i){
            pq.offer(new int[]{costs[left],left++,0});
            if(left<=right) pq.offer(new int[]{costs[right],right--,1});
        }
        long ans=0;
        for(int i=0;i<k;++i){
            int[] top=pq.poll();
            ans+=top[0];
            if(left<=right){
                if(top[1]<=left&&top[2]==0) pq.offer(new int[]{costs[left],left++,0});
                else if(top[1]>=right&&top[2]==1) pq.offer(new int[]{costs[right],right--,1});
                else if(top[2]==0) pq.offer(new int[]{costs[left],left++,0});
                else pq.offer(new int[]{costs[right],right--,1});
            }
        }
        return ans;
    }
}