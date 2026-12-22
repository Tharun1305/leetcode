class Solution {
    Map<Integer,List<Integer>> m=new HashMap<>();
    Random r=new Random();
    public Solution(int[] nums) {
        for(int i=0;i<nums.length;++i) m.computeIfAbsent(nums[i],k->new ArrayList<>()).add(i);
    }
    public int pick(int target) {
        List<Integer> l=m.get(target);
        return l.get(r.nextInt(l.size()));
    }
}