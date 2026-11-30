class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        int n = nums.length;
        int total_subset = 1<<n;
        List<List<Integer>>  ans = new ArrayList<>();
        for(int i=0; i<total_subset; i++){ // subset element 
            List<Integer>  list = new ArrayList<>();
            for(int subset_idx = 0; subset_idx< n; subset_idx++){
                int mask = 1<<subset_idx;
                if((i & mask) !=0) list.add(nums[subset_idx]);
            }
            ans.add(list);
        }
        return ans;
    }
}