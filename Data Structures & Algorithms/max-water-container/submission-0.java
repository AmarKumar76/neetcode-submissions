class Solution {
    public int maxArea(int[] heights) {
        int n = heights.length;
        int low = 0;
        int high = n-1;
        int area = 0;
        int max = 0;
        while(low<high){
            int length= Math.min(heights[low] ,heights[high]);
            int breadth = high-low;
            area = length*breadth;
            max= Math.max(max,area);
            if(heights[low]<heights[high]){
                low++;
            }else{
                high--;
            }
        }
        return max;
    }
}
