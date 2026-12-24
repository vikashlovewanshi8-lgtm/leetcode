class Solution {
    public static double power(double x,long n){
        if(n == 0){return 1;}
        double halfpower =power(x ,n/2);
        double sqr =halfpower *halfpower;
        if(n % 2 != 0){
            sqr = x * sqr;
        }
        return sqr;
    }
    public double myPow(double x, int n) {
        long N = n;
        if( N<0){
        return 1/power(x,-N);
        }
        return power(x,N);
            }
}