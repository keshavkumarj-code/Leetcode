class Solution {
    public boolean isPerfectSquare(int num) {
         long l=1;
        long h=num;
        while(l<=h) {
            long mid=l+(h-l)/2;
            long squ=mid*mid;
            if (squ==num) return true;
            if (squ<num) l=mid+1;
            else h=mid-1;
        }
        return false;
    }
}