class Solution {
    public String frequencySort(String s) {
        int n=s.length();
        int[] cnt=new int[128];
        for(int i=0;i<n;i++)cnt[s.charAt(i)]++;
        List<Character>[] buckets=new List[n+1];
        for(int i=0;i<128;i++){
            int f=cnt[i];
            if(f>0){
                if(buckets[f]==null)buckets[f]=new ArrayList<>();
                buckets[f].add((char)i);
            }
        }
        StringBuilder sb=new StringBuilder(n);
        for(int f=n;f>0;f--){
            List<Character> list=buckets[f];
            if(list!=null){
                for(int i=0;i<list.size();i++){
                    char ch=list.get(i);
                    for(int k=0;k<f;k++)sb.append(ch);
                }
            }
        }
        return sb.toString();
    }
}