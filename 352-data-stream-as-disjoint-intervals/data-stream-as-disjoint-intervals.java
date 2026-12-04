
class SummaryRanges {
    TreeSet<Integer> nums;

    public SummaryRanges() {
        nums=new TreeSet<>();
    }

    public void addNum(int value) {
        nums.add(value);
    }

    public int[][] getIntervals() {
        List<int[]> ans=new ArrayList<>();
        if(nums.isEmpty()) return new int[0][0];
        int start=nums.first(),end=start;
        for(int val:nums.tailSet(start+1)) {
            if(val-end==1) end=val;
            else {
                ans.add(new int[]{start,end});
                start=end=val;
            }
        }
        ans.add(new int[]{start,end});
        return ans.toArray(new int[ans.size()][]);
    }
}
