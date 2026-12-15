class Solution {
    public int maxArea(int[] height) {
        int ans=0;
        int n=height.length;
        int lp=0;
        int rp=n-1;
        while(lp<rp){
            int width=rp-lp;
            int ht=Math.min(height[lp],height[rp]);
            int area=ht*width;
            ans=Math.max(area,ans);
            if(height[lp]<height[rp]) lp++;
            else rp--;
        }
        return ans;
    }
}