class Solution {
    public String replaceDigits(String s) {
        String ans ="";
        int ascii_num =0;
        int ascii =0;
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            if(i%2==0){
                ascii = ch- 96;
                ans += ch;
            }
            else {
                ascii_num = ch- 48;
                int total = (ascii+ascii_num);
                ans +=(char)(total+96);
                }
            
            
            
        }
        return ans;
    }
}