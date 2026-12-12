class Solution {
    public int[] twoSum(int[] nums, int target) {
        final int n = nums.length;
        final Map<Integer, Integer> indices = new HashMap<>(n);

        int complement;
        for (int i = 0; i < n; i++) {
            complement = target - nums[i];
            if (indices.containsKey(complement)) {
                return new int[] {indices.get(complement), i};
            }
            indices.put(nums[i], i);
        }
        return new int[] {-1, -1};
    }
}
