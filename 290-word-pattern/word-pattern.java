class Solution {
    public boolean wordPattern(String pattern, String s) {
            HashMap<Character,String> map = new HashMap<>();
            Set<String> set = new HashSet<>();
            String[] arr = s.split(" ");
            int n = pattern.length();
            if( n!= arr.length) return false;
            for(int i=0; i<n; i++){
                char ch = pattern.charAt(i);
                String st = arr[i];

                if(map.containsKey(ch)){
                    String word = map.get(ch);
                    if(!word.equals(st))  return false;
                } else{
                    if(set.contains(st)) return false;
                    else{
                        map.put(ch,st);
                        set.add(st);
                    }
                }
            }
            return  true;
        }
}