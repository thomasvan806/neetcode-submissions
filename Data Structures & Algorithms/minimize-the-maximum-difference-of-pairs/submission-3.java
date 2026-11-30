class Solution {
    public int minimizeMax(int[] nums, int p) {
        if (p == 0) return 0;

        Arrays.sort(nums);

        int left = 0;
        int right = nums[nums.length - 1] - nums[0];
        int result = right;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            int pairsFormed = 0;
            int i = 0;
            int diff = 0;
            while (i <= nums.length - 2 && pairsFormed < p) {
                int num1 = nums[i];
                int num2 = nums[i + 1];
                diff = num2 - num1;
                if (diff <= mid) {
                    i += 2;
                    pairsFormed ++;
                } else {
                    i ++;
                }
            }
            if (pairsFormed == p) {
                result = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return result;
    }
}