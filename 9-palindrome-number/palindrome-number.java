class Solution {
    public boolean isPalindrome(int x) {
         int n=x;
        if(x<0){
            return false;
           // x=-x;
        }
        int res = 0;
        while(n > 0){
            int digit=n % 10;
            res = res *10 + digit;
            n /=10;

        }
          if(res == x){
            return true;}
          
      return false;  
    }
}