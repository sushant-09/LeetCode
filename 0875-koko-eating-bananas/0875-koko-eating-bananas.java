class Solution {
    private boolean check(int[] piles, int k, int h){
        long hours=0;
        for(int i:piles){
            hours += (i+k-1)/k;
        }
        return hours<=h;
    }
    public int minEatingSpeed(int[] piles, int h) {
        int l=1, r=Integer.MIN_VALUE;
        for(int i:piles){
            r=Math.max(i,r);
        }
        int res=r;
        while(l<=r){
            int mid = l+(r-l)/2;
            if(check(piles,mid,h)){
                res=mid;
                r=mid-1;
            }else{
                l=mid+1;
            }
        }
        return res;
    }
}