class Solution {
    public int trap(int[] height) {
        int n=height.length;
        int l=1, r=n-2;
        int leftMax=height[0], rightMax=height[n-1];
        int water=0;
        while(l<=r){
            if(leftMax<=rightMax){
                water += Math.max(0,leftMax-height[l]);
                leftMax=Math.max(leftMax,height[l]);
                l++;
            } else{
                water += Math.max(0,rightMax-height[r]);
                rightMax = Math.max(rightMax, height[r]);
                r--;
            }
        }
        return water;
    }
}