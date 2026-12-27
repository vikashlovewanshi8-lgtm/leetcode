class Solution {
    public int reverse(int x) {
        boolean isNegative = (x<0);
            int reverse = 0 ;
            if(x<0){
                x=-x;
            }
    
        while( x > 0 ){
            int rem= x%10;
            if(reverse>(Integer.MAX_VALUE - rem)/10){
                return 0;
            }
            reverse = (reverse *10) + rem;
            x =x/10;
        }
        if(isNegative){
            return -reverse;
        }
        return reverse;
        
    }
}