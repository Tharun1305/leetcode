class Solution {
    public double[] medianSlidingWindow(int[] nums,int k) {
        int n=nums.length;
        double[] ans=new double[n-k+1];
        java.util.PriorityQueue<Integer> lo=new java.util.PriorityQueue<>(java.util.Collections.reverseOrder());
        java.util.PriorityQueue<Integer> hi=new java.util.PriorityQueue<>();
        java.util.Map<Integer,Integer> delayed=new java.util.HashMap<>();
        int loSize=0,hiSize=0;
        for(int i=0;i<n;++i){
            int x=nums[i];
            if(lo.isEmpty()||x<=lo.peek()){lo.offer(x);++loSize;}
            else{hi.offer(x);++hiSize;}
            if(loSize>hiSize+1){hi.offer(lo.poll());--loSize;++hiSize;}
            else if(hiSize>loSize){lo.offer(hi.poll());++loSize;--hiSize;}
            if(i>=k){
                int out=nums[i-k];
                delayed.put(out,delayed.getOrDefault(out,0)+1);
                if(out<=lo.peek()){
                    --loSize;
                    if(out==lo.peek())while(!lo.isEmpty()&&delayed.getOrDefault(lo.peek(),0)>0){int v=lo.poll();delayed.put(v,delayed.get(v)-1);}
                }else{
                    --hiSize;
                    if(out==hi.peek())while(!hi.isEmpty()&&delayed.getOrDefault(hi.peek(),0)>0){int v=hi.poll();delayed.put(v,delayed.get(v)-1);}
                }
                if(loSize>hiSize+1){hi.offer(lo.poll());--loSize;++hiSize;}
                else if(hiSize>loSize){lo.offer(hi.poll());++loSize;--hiSize;}
                while(!lo.isEmpty()&&delayed.getOrDefault(lo.peek(),0)>0){int v=lo.poll();delayed.put(v,delayed.get(v)-1);}
                while(!hi.isEmpty()&&delayed.getOrDefault(hi.peek(),0)>0){int v=hi.poll();delayed.put(v,delayed.get(v)-1);}
            }
            if(i>=k-1){
                ans[i-k+1]=(k&1)==1?(double)lo.peek():((double)lo.peek()+(double)hi.peek())/2.0;
            }
        }
        return ans;
    }
}