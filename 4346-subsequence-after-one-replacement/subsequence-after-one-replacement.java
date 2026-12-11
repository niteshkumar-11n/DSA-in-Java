
class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        int[] left = new int[n + 1];
        int[] right = new int[n + 1];

        Arrays.fill(left, -2);
        Arrays.fill(right, -2);

        left[0] = -1;

        int j = 0;

        // Prefix matching
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }

            if (j < m) {
                left[i + 1] = j;
                j++;
            } else {
                break;
            }
        }

        // Already a subsequence
        if (left[n] != -2) return true;

        right[n] = m;
        j = m - 1;

        // Suffix matching
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }

            if (j >= 0) {
                right[i] = j;
                j--;
            } else {
                break;
            }
        }

        // Try replacing each character
        for (int i = 0; i < n; i++) {
            if (left[i] != -2 &&
                right[i + 1] != -2 &&
                left[i] + 1 < right[i + 1]) {
                return true;
            }
        }

        return false;
    }
}
