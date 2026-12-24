class Solution {
    public int maxArea(int[] heights) {
        final int n = heights.length;
        int left = 0;
        int right = n - 1;
        int length, width, area;
        int maxArea = -1;
        while (left < right) {
            length = right - left;
            if (heights[left] <= heights[right]) {
                width = heights[left];
                left++;
            } else {
                width = heights[right];
                right--;
            }
            area = length * width;
            maxArea = Math.max(area, maxArea);
        }
        return maxArea;
    }
}
