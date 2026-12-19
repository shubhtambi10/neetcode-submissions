class Solution {
    public int trap(int[] height) {
        int water = 0;
        int maxWater = 0;
        int htLength = height.length;
        int[] prefixMax = new int[htLength];
        int[] suffixMax = new int[htLength];
        int left = 0;
        int right = htLength - 1;
        int leftMax = 0;
        int rightMax = 0;
        while(left < htLength && right >= 0){
            leftMax = Math.max(leftMax, height[left]);
            rightMax = Math.max(rightMax, height[right]);
            prefixMax[left] = leftMax;
            suffixMax[right] = rightMax;
            left++;
            right--;
        }
        for(int i = 0;i< htLength;i++){
            //[1,5,2,3,4]
            //[1,5,5,5,5] ==> prefix
            //[5,5,4,4,4] ==> suffix
            //[0,0,2,1,0]==> water
            maxWater += (Math.min(prefixMax[i], suffixMax[i]) - height[i]);
        }
        return maxWater;
    }
}
