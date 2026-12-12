class Solution {
    public int[] productExceptSelf(int[] nums) {
        final int n = nums.length;
        if (n == 2) {
            return new int[] { nums[1], nums[0] };
        }
        final int[] preProducts = new int[n];
        final int[] postProducts = new int[n];
        final int[] products = new int[n];

        preProducts[0] = nums[0];
        for (int i = 1; i < n; i++) {
            preProducts[i] = preProducts[i - 1] * nums[i];
        }

        postProducts[n - 1] = nums[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            postProducts[i] = postProducts[i + 1] * nums[i];
        }

        products[0] = postProducts[1];
        products[n - 1] = preProducts[n - 2];
        for (int i = 1; i < n - 1; i++) {
            products[i] = preProducts[i - 1] * postProducts[i + 1];
        }
        return products;
    }
}
