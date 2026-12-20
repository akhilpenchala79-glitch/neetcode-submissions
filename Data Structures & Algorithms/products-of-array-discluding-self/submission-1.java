class Solution {
    public int[] productExceptSelf(int[] nums) {

        int n = nums.length;
        int rightp = 1;
        int leftp = 1;

        int[] ans = new int[n];

        // Calculate right products
        for (int i = n - 1; i >= 0; i--) {
            ans[i] = rightp;
            rightp = rightp * nums[i];
        }

        // Multiply with left products
        for (int i = 0; i < n; i++) {
            ans[i] = ans[i] * leftp;
            leftp = leftp * nums[i];
        }

        return ans;
    }
}