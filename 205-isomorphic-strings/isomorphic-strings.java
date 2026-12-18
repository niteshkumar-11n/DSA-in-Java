class Solution {
    public boolean isIsomorphic(String s, String t) {
            HashMap<Character,Character> map = new HashMap<>();
            Set<Character> set = new HashSet<>();
            int n = s.length();
            if( n!= t.length()) return false;
            for(int i=0; i<n; i++){
                char ch1 = s.charAt(i);
                char ch2 = t.charAt(i);

                if(map.containsKey(ch1)){
                    char val = map.get(ch1);
                    if(val != ch2)  return false;
                } else{
                    if(set.contains(ch2)) return false;
                    else{
                        map.put(ch1,ch2);
                        set.add(ch2);
                    }
                }
            }
            return  true;
        }
}