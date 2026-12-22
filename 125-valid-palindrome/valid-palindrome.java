class Solution {
    public boolean isPalindrome(String s) {
        int left = 0;
        int rigth = s.length() - 1;

        while (left <= rigth) {

            if (!Character.isLetterOrDigit(s.charAt(left))) {
                left++;
                continue;
            } else if (!Character.isLetterOrDigit(s.charAt(rigth))) {
                rigth--;
                continue;
            } else {
                if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(rigth))) {
                    return false;
                }
            }
            left++;
            rigth--;
        }
        return true;
    }
}