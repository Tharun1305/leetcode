class Solution {
    public int[] dailyTemperatures(int[] temperatures){
        int n=temperatures.length;
        int[] ans=new int[n];
        Deque<Integer> stack=new ArrayDeque<>();
        for(int i=0;i<n;++i){
            while(!stack.isEmpty()&&temperatures[i]>temperatures[stack.peek()]){
                int idx=stack.pop();
                ans[idx]=i-idx;
            }
            stack.push(i);
        }
        return ans;
    }
}