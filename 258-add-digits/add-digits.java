class Solution {
    public int addDigits(int num) {
           if(num < 10){
            return num;
           }

        return addDigits(add(num));
    }
    public static int add(int num){
        if(num == 0){
            return 0;
        }
        int k = num % 10;
        int m = add(num / 10);

        return k + m ;
    }
}