class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int i=0;
        int mx=0;
        int j=0;
        int c=0;
        while(i<nums.length){
            if(nums[i]==1){
                c++;
            }else if(nums[i]==0){
                mx=Math.max(mx,c);
                c=0;
            }  
            mx=Math.max(mx,c);
            i++; 
        }
        return mx;
    }
}