class Solution {
    public boolean hasDuplicate(int[] nums) {
        final int n = nums.length;
        final Set<Integer> seen = new HashSet<>(n);

        for (final int num: nums) {
            if (!seen.add(num)) {
                return true;
            }
        }
        return false;
    }
}