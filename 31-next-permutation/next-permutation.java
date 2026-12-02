class Solution {
    public void nextPermutation(int[] nums) {
        int dip=-1;
        int n=nums.length-1;

      for(int j=n; j>0; j-- ){
        if(nums[j]>nums[j-1]){
            dip=j-1;
            break;
        }
      }
        if(dip==-1){
                     reverse(nums,0,n);
                     return ;
        }
      for(int i=n ; i>dip;i--){
        if(nums[i]>nums[dip]){
            int temp=nums[dip];
            nums[dip]=nums[i];
            nums[i]=temp;
            break;
        }
            
      }
      reverse(nums,dip+1,n);
       return ;
    }
    public static void reverse(int nums[],int dip,int n){
         while(dip<n){
    int temp=nums[dip];
    nums[dip]=nums[n];
    nums[n]=temp;
    dip++;
    n--;
  }


    }
}