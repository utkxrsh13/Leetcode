class Solution {
    public int maxArea(int[] height) {
        int l =0;
        int r = height.length-1;

        int maxArea = Integer.MIN_VALUE;
        int res=0;
        while(l < r){
            maxArea = Math.min(height[l], height[r]) * (r-l) ;
            if(res< maxArea){
                res = maxArea;
            }
            if(height[l] < height[r]){
                l++;
            }else{
                r--;
            }
        }
        return res;
    }
}