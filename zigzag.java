class Solution {
    public String convert(String s, int numRows) {
        String[] output = new String[numRows];
        boolean Flag = true;
        int i = 0;
        int len = 0;
        for (int j = 0; j < numRows; j++) {
            output[j] = "";
        }
        if (numRows == 1) {
            return s;
        }
        while (len != s.length()) {
            output[i] += s.charAt(len);
            len++;
            if (i == numRows - 1) {
                Flag = false;
            } else if (i == 0) {
                Flag = true;
            }
            if (Flag) {
                i++;
            } else {
                i--;
            }
        }
        return String.join("", output);

    }
}