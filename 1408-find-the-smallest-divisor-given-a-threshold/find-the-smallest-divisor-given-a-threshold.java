class Solution {
    public static int summ(int arr[],int mid){
      int sum = 0;
        for(int i=0; i < arr.length; i++){
            sum+= Math.ceil((double)(arr[i])/(double)mid);
            
        }
        return sum;
    }
    public int smallestDivisor(int[] nums, int threshold) {
        int low = 1;
        int high = 0;
        for(int w:nums){
            high = Math.max(high,w);
        }
       int ans =0;
        while(low <=high){
            int mid = low + (high - low) / 2;
            if(summ(nums,mid) <= threshold){
                ans = mid ;
                high =mid - 1;
            }else{
                low =mid + 1;
            }

        }
         return ans;      
    }
}