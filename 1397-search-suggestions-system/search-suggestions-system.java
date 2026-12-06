class Solution {
    public List<List<String>> suggestedProducts(String[] products,String searchWord){
        Arrays.sort(products);
        List<List<String>> res=new ArrayList<>();
        int left=0,right=products.length-1;
        for(int i=0;i<searchWord.length();++i){
            char c=searchWord.charAt(i);
            while(left<=right&&(products[left].length()<=i||products[left].charAt(i)!=c)) ++left;
            while(left<=right&&(products[right].length()<=i||products[right].charAt(i)!=c)) --right;
            List<String> row=new ArrayList<>();
            int limit=Math.min(left+2,right);
            for(int j=left;j<=limit;++j) row.add(products[j]);
            res.add(row);
        }
        return res;
    }
}