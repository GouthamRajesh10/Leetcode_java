import java.math.BigInteger;

class Solution {
    public int reverse(int x) {
        int temp = x;
        int sum = 0;
        while (temp != 0) {
            int y = temp % 10;
            if (sum > Integer.MAX_VALUE / 10 || (sum == Integer.MAX_VALUE / 10 && y > 7)) {
                return 0; // Overflow case
            }
            if (sum < Integer.MIN_VALUE / 10 || (sum == Integer.MIN_VALUE / 10 && y < -8)) {
                return 0; // Underflow case
            }
            sum = sum * 10 + y;
            temp = temp / 10;
        }
        BigInteger high = BigInteger.valueOf(2).pow(31);
        high.subtract(BigInteger.ONE);
        BigInteger low = BigInteger.valueOf(-2).pow(31);
        if (x > Integer.MAX_VALUE || x < Integer.MIN_VALUE) {
            return 0;
        }

        return sum;

    }
}