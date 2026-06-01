class Solution {
    public int[] countBits(int n) {
        int[] arr = new int[n + 1];
        for (int i = 0; i < n + 1; i++) {
            int count = 0;
            char[] temp = Integer.toBinaryString(i).toCharArray();
            for (char c : temp) {
                if (c == '1') {
                    count++;
                }
            }
            arr[i] = count;

        }
        return arr;
    }
}