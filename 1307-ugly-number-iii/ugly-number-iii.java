class Solution {

    public long gcd(long a, long b) {
    while (b != 0) {
        long rem = a % b;
        a = b;
        b = rem;
    }
    return a;
}
public  long countUglyNo( long n,long a,long b, long c){
    long count  = n/a+n/b+n/c;
    count -= n/lcm(a,b);
    count -= n/lcm(c,b);
    count -= n/lcm(a,c);
    count +=n/lcm(lcm(a,b),c);
    return count;

}
public long  lcm(long a, long b) {
    return (a / gcd(a, b)) * b;
}
public int nthUglyNumber(int n, int a, int b, int c) {
    long l = 1;
    long result = 2_000_000_000L;
    long r = 2_000_000_000L;
    while(l<=r){
        long mid = l+(r-l)/2;
        if(countUglyNo(mid, a, b, c)>=n){
            result = mid;
            r= mid-1;;
        } else{
            l = mid+1;
        }
    }
    return (int)result;
}
}