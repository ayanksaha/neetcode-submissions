class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        final Set<Integer> seen = new HashSet<>();
        int maxLength = 1;
        int length = 1;
        for (int num : nums) {
            seen.add(num);
        }

        for (int num : nums) {
            if (!seen.contains(num - 1)) {
                length = 1;
                while (seen.contains(num + length)) {
                    length++;
                }
                maxLength = Math.max(maxLength, length);
            }
        }
        return maxLength;
    }
}
