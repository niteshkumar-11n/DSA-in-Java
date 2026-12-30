class Solution {
   public String kthDistinct(String[] arr, int k) {
            HashMap<String,Integer> set = new HashMap<>();
            String ans ="";
            for(int i = 0; i < arr.length; i++) {
                if(set.containsKey(arr[i])){
                    int freq = set.get(arr[i]);
                    set.put(arr[i],(freq+1));
                }else {
                    set.put(arr[i],1);
                }
            }
            int count =0;
            for (int i = 0; i < arr.length; i++) {
                if (set.get(arr[i])  == 1) {
                    count++;
                    if (count ==k)  return ans = arr[i];
                }

            }
            return ans;
        }
}