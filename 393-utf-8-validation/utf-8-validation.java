class Solution {
    public boolean validUtf8(int[] data) {
        int c=0;
        for(int x:data){
            if(c==0){
                if((x>>7)==0) continue;
                else if((x>>5)==0b110) c=1;
                else if((x>>4)==0b1110) c=2;
                else if((x>>3)==0b11110) c=3;
                else return false;
            }else{
                if((x>>6)!=0b10) return false;
                c--;
            }
        }
        return c==0;
    }
}