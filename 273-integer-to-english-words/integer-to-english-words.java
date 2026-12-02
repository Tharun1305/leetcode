class Solution {
    String[] a={"","One","Two","Three","Four","Five","Six","Seven","Eight","Nine","Ten","Eleven","Twelve","Thirteen","Fourteen","Fifteen","Sixteen","Seventeen","Eighteen","Nineteen"};
    String[] b={"","","Twenty","Thirty","Forty","Fifty","Sixty","Seventy","Eighty","Ninety"};
    String[] c={"","Thousand","Million","Billion"};

    public String numberToWords(int n) {
        if(n==0) return "Zero";
        StringBuilder s=new StringBuilder();
        int i=0;
        while(n>0) {
            if(n%1000!=0) {
                String t=helper(n%1000);
                if(i>0) t+=" "+c[i];
                s.insert(0,t+" ");
            }
            n/=1000;
            ++i;
        }
        return s.toString().trim();
    }

    String helper(int n) {
        if(n==0) return "";
        if(n<20) return a[n];
        if(n<100) return b[n/10]+(n%10>0?" "+a[n%10]:"");
        return a[n/100]+" Hundred"+(n%100>0?" "+helper(n%100):"");
    }
}