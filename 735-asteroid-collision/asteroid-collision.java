class Solution {
    public int[] asteroidCollision(int[] asteroids){
        Deque<Integer> stack=new ArrayDeque<>();
        for(int ast:asteroids){
            boolean alive=true;
            while(alive&&ast<0&&!stack.isEmpty()&&stack.peekLast()>0){
                int top=stack.peekLast();
                if(top<-ast){
                    stack.pollLast();
                }else if(top==-ast){
                    stack.pollLast();
                    alive=false;
                }else{
                    alive=false;
                }
            }
            if(alive) stack.offerLast(ast);
        }
        int[] res=new int[stack.size()];
        for(int i=0;i<res.length;++i){
            res[i]=stack.pollFirst();
        }
        return res;
    }
}