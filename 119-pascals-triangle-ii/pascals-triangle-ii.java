class Solution {
    
    public List<Integer> getRow(int rowIndex) {
        List<Integer> ans=new ArrayList<>();
        for(int i=0;i<=rowIndex;++i){
            ans.add(0);
        }
        ans.set(0,1);
        for(int row=1;row<=rowIndex;++row){
            for(int col=row;col>=1;--col){
                ans.set(col,ans.get(col)+ans.get(col-1));
            }
        }
        return ans;
    }
}

    