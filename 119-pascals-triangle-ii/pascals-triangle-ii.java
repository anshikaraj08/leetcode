class Solution {
    public int generate(int row,int col,List<List<Integer>> ans){
        if(col==0 || col==row) return 1;
        return ans.get(row-1).get(col-1)+ans.get(row-1).get(col);
    }
    public List<Integer> getRow(int rowIndex) {
        List<List<Integer>> ans=new ArrayList<>();
        for(int i=0;i<=rowIndex;++i){
            List<Integer> curr=new ArrayList<>();
            for(int col=0;col<=i;++col){
                curr.add(generate(i,col,ans));
            }
            ans.add(curr);

        }
        return ans.get(rowIndex);
    }
}

    