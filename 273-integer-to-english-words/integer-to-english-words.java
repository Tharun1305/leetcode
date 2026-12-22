class Solution {
    String[] a={"","One","Two","Three","Four","Five","Six","Seven","Eight","Nine","Ten","Eleven","Twelve","Thirteen","Fourteen","Fifteen","Sixteen","Seventeen","Eighteen","Nineteen"};
    String[] b={"","","Twenty","Thirty","Forty","Fifty","Sixty","Seventy","Eighty","Ninety"};
    String[] c={"","Thousand","Million","Billion"};
    public String numberToWords(int num) {
        if(num==0) return "Zero";
        StringBuilder ans=new StringBuilder();
        int i=0;
        while(num>0){
            int n=num%1000;
            if(n!=0){
                String s=convert(n);
                if(i>0) s+=" "+c[i];
                ans.insert(0,s+" ");
            }
            num/=1000;
            ++i;
        }
        return ans.toString().trim();
    }
    String convert(int n) {
        String s="";
        if(n>=100){
            s+=a[n/100]+" Hundred";
            n%=100;
            if(n>0) s+=" ";
        }
        if(n>=20){
            s+=b[n/10];
            if(n%10>0) s+=" "+a[n%10];
        }else if(n>0) s+=a[n];
        return s;
    }
}