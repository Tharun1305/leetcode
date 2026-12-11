class Solution {
    public String convertDateToBinary(String date) {
        int y=Integer.parseInt(date.substring(0,4)),m=Integer.parseInt(date.substring(5,7)),d=Integer.parseInt(date.substring(8,10));
        return Integer.toBinaryString(y)+"-"+Integer.toBinaryString(m)+"-"+Integer.toBinaryString(d);
    }
}