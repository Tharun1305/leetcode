class Solution {
    public int poorPigs(int buckets,int minutesToDie,int minutesToTest) {
        int states=minutesToTest/minutesToDie+1,pigs=0,cap=1;
        while(cap<buckets){cap*=states;pigs++;}
        return pigs;
    }
}