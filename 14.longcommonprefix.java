
class Solution {
    public String longestCommonPrefix(String[] strs) {
        String out;
        out = strs[0];
        int j = 0;
        String output = "";
        if (strs.length > 1) {
            for (int i = 1; i < strs.length; i++) {
                j = 0;
                output = "";
                while (j < strs[i].length() && j < out.length()) {

                    if (out.charAt(j) == strs[i].charAt(j)) {
                        output += out.charAt(j);
                        j++;
                    } else {
                        break;
                    }
                }
                out = output;
            }
        } else {
            return out;
        }
        return output;

    }
}