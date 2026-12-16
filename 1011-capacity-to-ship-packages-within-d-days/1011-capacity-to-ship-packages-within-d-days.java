class Solution {
    private boolean check(int[] weights, int d, int capacity){
        int days=1, remaining=capacity;
        for(int i:weights){
            if(remaining>=i){
                remaining -= i;
            } else{
                days++;
                remaining=capacity-i;
                continue;
            }
        }
        return days<=d;
    }
    public int shipWithinDays(int[] weights, int days) {
        int l=weights[0], r=0;
        for(int i:weights){
            l=Math.max(i,l);
            r+=i;
        }
        int res=r;
        while(l<=r){
            int mid = l+(r-l)/2;
            if(check(weights,days,mid)){
                res=mid;
                r=mid-1;
            }else{
                l=mid+1;
            }
        }
        return res;
    }
}