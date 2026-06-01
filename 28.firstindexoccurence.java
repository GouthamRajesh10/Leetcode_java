class Solution {
    public int strStr(String haystack, String needle) {
        int len1 = haystack.length();
        int len2 = needle.length();
        boolean check = false;
        char[] arr1 = new char[len1];
        char[] arr2 = new char[len2];
        arr1 = haystack.toCharArray();
        arr2 = needle.toCharArray();
        if (haystack.contains(needle)) {
            for (int i = 0; i < haystack.length(); i++) {
                int j = 0;
                int k = i;
                while (j < len2) {

                    if (arr1[k] == arr2[j]) {
                        check = true;
                    } else {
                        check = false;
                        break;
                    }
                    j++;
                    k++;
                }
                if (check == true) {
                    return i;
                }
            }
        }
        return -1;
    }
}