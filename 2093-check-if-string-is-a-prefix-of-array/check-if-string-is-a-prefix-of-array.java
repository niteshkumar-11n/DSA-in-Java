class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String result = "";
        int n = words.length;
        for (int i=0; i<n; i++){
            result +=words[i];
            if(result.equals(s)) return true;
            if (result.length()>= s.length()) return false;
        }
        return false;
    }
}