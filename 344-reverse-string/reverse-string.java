class Solution {
    public void reverseString(char[] s) {
        // int low =0;
        // int high = s.length - 1;
        // while( low <= high){
        //     char temp = s[low];
        //      s[low] = s[high];
        //     s[high] = temp;
        //     low++;
        //     high--;  
        // }

        reverse(s,0,s.length-1);
    }
    public static int reverse(char arr[],int k,int j){
        if(k == arr.length/2){
            return 0;
        }
       int r= reverse(arr,k+1,j-1);
       char temp =arr[k];
        arr[k]=arr[j];
        arr[j]=temp;
        return r;
        
    }
}