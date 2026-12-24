class Solution {
    public int trap(int[] height) {
        //Question is about trapping water in every index, so max height will store more water.
        int maxLeft = height[0];
        int maxRight = height[height.length-1];
        int totalWater = 0;
        int l = 0; int r = height.length-1;
        while(l<r){
            if(height[l]<=height[r]){
                l++;
                maxLeft = Math.max(maxLeft,height[l]);
                totalWater+= Math.max(0,maxLeft-height[l]);
            }
            else{
                r--;
                maxRight= Math.max(maxRight,height[r]);
                totalWater+= Math.max(0,maxRight-height[r]);
            }

        }
        return totalWater;
    }
}
