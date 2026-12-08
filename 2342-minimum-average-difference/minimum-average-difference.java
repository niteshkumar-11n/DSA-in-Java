class Solution {
    public int minimumAverageDifference(int[] nums) {
        long sum =0;
        int index =0;
        int n =nums.length;
        for(int i=0; i<nums.length; i++){
            sum+= nums[i];
        }
        long min = Integer.MAX_VALUE;
        long sum1 = 0;
        long Avg1 = 0;
        for(int i=0; i<nums.length; i++){
            sum1+= nums[i];
            if((n-i-1)>0) Avg1 = (sum-sum1)/(n-i-1);
            else Avg1 = 0;
            long Avg2 = sum1/(i+1);
            long avg = Math.abs(Avg1-Avg2);
            if(avg < min) {
                min = avg;
                index = i;
            }
        }
        return index;
    }
}