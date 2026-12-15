class Solution {
    private double pow(double x, long n){
        if(n==0) return 1.0;
        double mid = pow(x,n/2);
        if(n%2==0){
            return mid*mid;
        }
        return x*mid*mid;
    }
    public double myPow(double x, int n) {
        long N=n;
        if(N<0){
            return 1.0/pow(x,-N);
        }
        return pow(x,N);
    }

}