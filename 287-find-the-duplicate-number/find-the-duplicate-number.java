class Solution {
    public int findDuplicate(int[] nums) {
        Arrays.sort(nums);
        
        int b=0;
        
        for(int j=1;j<nums.length;j++){
         if(nums[j]==nums[j-1]){b= nums[j];}
        
        }
    return b; }
   
}