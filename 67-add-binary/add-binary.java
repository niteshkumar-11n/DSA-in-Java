class Solution {
    public String addBinary(String a, String b) {
        int carry = 0;
        int n1 = a.length() , n2 = b.length();
        StringBuilder sb = new StringBuilder();
        int a1=0, b1=0;
        int i=n1-1; int j=n2-1;
        while (i >= 0 || j >= 0 || carry > 0){
            if(i >= 0) a1 = a.charAt(i) - '0';
            else a1 = 0;
            if(j >= 0)  b1 = b.charAt(j) - '0';
            else  b1 = 0;
            int sum = a1+b1+carry;
            if(sum%2==0) sb.append('0');
            else sb.append('1');
            carry = sum/2;
            i--;
            j--;
        }
        return sb.reverse().toString();
    }
}