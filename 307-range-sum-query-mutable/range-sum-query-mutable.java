class NumArray {
    int[] a;
    int n;

    public NumArray(int[] nums) {
        n=nums.length;
        a=new int[n+1];
        for(int i=0;i<n;i++) updateTree(i+1,nums[i]);
    }

    void updateTree(int i,int v) {
        while(i<=n) {
            a[i]+=v;
            i+=i&-i;
        }
    }

    public void update(int index,int val) {
        int d=val-sumRange(index,index);
        updateTree(index+1,d);
    }

    int query(int i) {
        int s=0;
        while(i>0) {
            s+=a[i];
            i-=i&-i;
        }
        return s;
    }

    public int sumRange(int left,int right) {
        return query(right+1)-query(left);
    }
}

