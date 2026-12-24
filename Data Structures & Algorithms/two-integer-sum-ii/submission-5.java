class Solution {
    public int[] twoSum(int[] numbers, int target) {
        final int n = numbers.length;
        int left = 0;
        int right = n - 1;
        int sum;

        while (left < right) {
            sum = numbers[left] + numbers[right];
            if (sum < target) {
                left++;
            } else if (sum > target) {
                right--;
            } else {
                return new int[] {left + 1, right + 1};
            }
        }
        return new int[] {-1, -1};
    }
}
