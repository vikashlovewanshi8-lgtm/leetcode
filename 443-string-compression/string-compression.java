class Solution {
    public int compress(char[] chars) {
        int n = chars.length;
        int indx = 0;
        for (int i = 0; i < n; i++) {
            char ch = chars[i];
            int count = 0;
            while (i < n && chars[i] == ch) {
                count++;
                i++;
            }
            chars[indx++] = ch;
            if (count > 1) {
                for (char digit : Integer.toString(count).toCharArray()) {
                    chars[indx++] = digit;
                }
            }
            i--;
        }
        return indx;
    }
}