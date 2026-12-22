class Solution {
    public List<Integer> diffWaysToCompute(String expression) {
        List<Integer> ans=new ArrayList<>();
        for(int i=0;i<expression.length();++i){
            char c=expression.charAt(i);
            if(c=='+'||c=='-'||c=='*'){
                List<Integer> a=diffWaysToCompute(expression.substring(0,i));
                List<Integer> b=diffWaysToCompute(expression.substring(i+1));
                for(int x:a) for(int y:b){
                    if(c=='+') ans.add(x+y);
                    else if(c=='-') ans.add(x-y);
                    else ans.add(x*y);
                }
            }
        }
        if(ans.isEmpty()) ans.add(Integer.parseInt(expression));
        return ans;
    }
}