class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);

        final int n = nums.length;
        int sum;
        final List<List<Integer>> result = new ArrayList<>();

        for (int left = 0; left < n; left++) {
            if (nums[left] > 0) {
                break;
            }
            if (left > 0 && nums[left] == nums[left - 1]) {
                continue;
            }

            int right = n - 1;
            int mid = left + 1;

            while (mid < right) {
                sum = nums[left] + nums[mid] + nums[right];

                if (sum < 0) {
                    mid++;
                } else if (sum > 0) {
                    right--;
                } else {
                    result.add(Arrays.asList(nums[left], nums[mid], nums[right]));
                    mid++;
                    right--;
                    while (mid < right && nums[mid] == nums[mid - 1]) {
                        mid++;
                    }
                }
            }
        }

        return result;
    }
}
