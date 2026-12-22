class Solution {
    public int findLUSlength(String[] strs) {
        int ans=-1;
        for(int i=0;i<strs.length;++i){
            boolean ok=true;
            for(int j=0;j<strs.length;++j)if(i!=j&&isSub(strs[i],strs[j])){ok=false;break;}
            if(ok&&strs[i].length()>ans)ans=strs[i].length();
        }
        return ans;
    }
    boolean isSub(String a,String b){
        int i=0,j=0;
        while(i<a.length()&&j<b.length()){if(a.charAt(i)==b.charAt(j))++i;++j;}
        return i==a.length();
    }
}