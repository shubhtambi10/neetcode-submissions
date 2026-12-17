class Solution {
    public int maxArea(int[] heights) {
        // min height diff && max index diff
        int heightLen = heights.length;
        int left = 0;
        int right = heightLen - 1;
        int maxWater = 0;
        int water = 0;
        while(left <= right){
            water = (right - left) * (Math.min(heights[left], heights[right]));
            if(heights[left] < heights[right]){
                left++;
            }else {
                right--;
            }
            maxWater = Math.max(maxWater, water);
        }
        return maxWater;
    }
}
