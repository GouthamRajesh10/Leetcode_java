class Solution {
    public boolean isPalindrome(int x) {
        int temp, sum = 0;
        int digit = x;
        while (x > 0) {
            temp = x % 10;
            sum = sum * 10 + temp;
            x = x / 10;
        }
        if (sum == digit) {
            return true;
        } else {
            return false;
        }
    }
}