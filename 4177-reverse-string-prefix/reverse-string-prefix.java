class Solution {
    public String reversePrefix(String s,int k) {
        char[] arr=s.toCharArray();
        for(int i=0,j=k-1;i<j;++i,--j) {
            char t=arr[i];
            arr[i]=arr[j];
            arr[j]=t;
        }
        return new String(arr);
    }
}