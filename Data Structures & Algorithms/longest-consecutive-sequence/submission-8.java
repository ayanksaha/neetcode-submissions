class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        final Set<Integer> seen = new TreeSet<>();
        int max = 1;
        int count = 1;
        for (int num : nums) {
            seen.add(num);
        }

        Iterator<Integer> iter = seen.iterator();
        int prev = iter.next();
        int next;
        while (iter.hasNext()) {
            next = iter.next();
            if (next - prev == 1) {
                count++;
                max = Math.max(max, count);
            } else {
                count = 1;
            }
            prev = next;
        }
        return max;
    }
}
