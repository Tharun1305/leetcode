class Solution {
    public int getMaxRepetitions(String s1,int n1,String s2,int n2) {
        int len1=s1.length(),len2=s2.length();
        int[] idxRec=new int[len2+1],cntRec=new int[len2+1];
        int idx=0,cnt=0;
        for(int k=1;k<=n1;++k){
            for(int i=0;i<len1;++i){
                if(s1.charAt(i)==s2.charAt(idx)){
                    ++idx;
                    if(idx==len2){idx=0;++cnt;}
                }
            }
            idxRec[k]=idx;
            cntRec[k]=cnt;
            for(int prev=0;prev<k;++prev){
                if(idxRec[prev]==idx){
                    int preCnt=cntRec[prev];
                    int patCnt=(cntRec[k]-preCnt)*((n1-prev)/(k-prev));
                    int remCnt=cntRec[prev+(n1-prev)%(k-prev)]-preCnt;
                    return (preCnt+patCnt+remCnt)/n2;
                }
            }
        }
        return cnt/n2;
    }
}