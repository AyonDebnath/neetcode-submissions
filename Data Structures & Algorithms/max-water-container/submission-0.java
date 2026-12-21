class Solution {
    public int maxArea(int[] heights) {
        int i = 0;
        int j = heights.length - 1;
        int maxArea = Integer.MIN_VALUE;
        while (i < j)
        {
            maxArea = Math.max(maxArea, (j-i)*Math.abs(Math.min(heights[j], heights[i])));

            if(heights[i] > heights[j])
            {
                j--;
            }
            else
            {
                i++;
            }
        }
        return maxArea;
    }
}
