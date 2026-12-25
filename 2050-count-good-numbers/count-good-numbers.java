class Solution {
    static final int M = 1000000007;
    public static long power(long a,long b){
        
        if(b == 0){return 1;}
        long halfpower =power(a , b/2);
        long sqr =(halfpower * halfpower) % M;
        if(b%2 != 0){
            sqr = (a * sqr) % M;
        }
        return sqr;
    }
    public int countGoodNumbers(long n) {
        return (int) ((power(5 ,(n+1)/2)  * power(4 , n/2))%M);
        
    }
}