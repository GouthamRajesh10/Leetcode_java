class Solution {
    public int removeDuplicates(int[] nums) {
        int[] arr = new int[nums.length];
        // int temp=nums[0];
        // arr[0]=nums[0];
        int j = 0;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] != nums[j]) {
                j++;
                nums[j] = nums[i];
            }
        }

        return j + 1;
    }
}