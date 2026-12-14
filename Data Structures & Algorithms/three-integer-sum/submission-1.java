class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        if (nums.length < 3)
            return Collections.emptyList();
        Arrays.sort(nums); //[-1,0,1,2,-1,-4] -> [-4, -1, -1, 0, 1, 2]
        final List<List<Integer>> threeSums = new LinkedList<>();

        int n = nums.length;
        int left = 0;
        int right = n - 1;
        int sum;

        for (int i = 0; i < n; i++) {
            if (nums[i] > 0) {
                break;
            }
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            left = i + 1;
            right = n - 1;

            while (left < right) {
                sum = nums[i] + nums[left] + nums[right];
                if (sum == 0) {
                    threeSums.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    left++;
                    right--;
                    while (left < right && nums[left] == nums[left - 1]) {
                        left++;
                    }
                } else if (sum < 0) {
                    left++;
                } else {
                    right--;
                }
            }
        }

        return threeSums;
    }
}
