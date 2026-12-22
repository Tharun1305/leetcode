class Solution {
    public int findMaximizedCapital(int k,int w,int[] profits,int[] capital) {
        int n=profits.length;
        int[][] proj=new int[n][2];
        for(int i=0;i<n;++i){proj[i][0]=capital[i];proj[i][1]=profits[i];}
        java.util.Arrays.sort(proj,(a,b)->Integer.compare(a[0],b[0]));
        java.util.PriorityQueue<Integer> pq=new java.util.PriorityQueue<>(java.util.Collections.reverseOrder());
        int idx=0;
        for(int i=0;i<k;++i){
            while(idx<n&&proj[idx][0]<=w)pq.offer(proj[idx++][1]);
            if(pq.isEmpty())break;
            w+=pq.poll();
        }
        return w;
    }
}