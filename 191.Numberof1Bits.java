class Solution {
    public int hammingWeight(int n) {
        String binary = Integer.toBinaryString(n);
        char[] arr = new char[binary.length()];
        arr = binary.toCharArray();
        int count = 0;
        for (char ch : arr) {
            if (ch == '1') {
                count++;
            }
        }
        return count;
    }
}