class Solution {
    public String longestCommonPrefix(String[] strs) {
        int n=strs.length;
        String ref=strs[0];
        // strs = ["flower","flow","flight"]
        // flower
        
        int m=ref.length();
        for(int i=0;i<m;++i){
            
            // char c=ref.chatAt(i);
            for(int row=0;row<n;++row){
                
                if(i>=strs[row].length() || ref.charAt(i)!=strs[row].charAt(i)){
                    //  // A shorter string or a different letter ends the prefix.
                    return ref.substring(0,i);
                }
            }
        }
        return ref;
    }
}