class Solution {
    public int singleNumber(int[] nums) {
        int i =0, n = nums.length;
        while( i != n){
            boolean flag = true;
            for(int j=0; j<n; j++){
                if(i ==j) continue;
                if(nums[i] ==nums[j]) flag = false;
            }
            if (flag ==true) return nums[i];
            i++;
        }
        return -1;


    }
}