class Solution {
    public int maxArea(int[] heights) {
        int area = Integer.MIN_VALUE;
        int l = 0;
        int r = heights.length-1;
        while(l<r){
            int height = Math.min(heights[l],heights[r]);
            int breadth = r-l;
            area = Math.max(area,height*breadth);

            if(heights[l]<heights[r]){
                l++;
            }
            else{
                r--;
            }
        }
        return area;
    }
}
