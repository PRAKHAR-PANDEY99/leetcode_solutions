class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        int[] left = new int[n];
        int[] right = new int[n];

        // Loop 1: match from the front
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }
            left[i] = j;          // m means not found
            if (j < m) j++;
        }

        // Loop 2: match from the back
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }
            right[i] = j;         // -1 means not found
            if (j >= 0) j--;
        }

        // Loop 3: replace s[i]
        for (int i = 0; i < n; i++) {
            int before = (i == 0) ? -1 : left[i - 1];
            int after = (i == n - 1) ? m : right[i + 1];

            if (after - before >= 2) {
                return true;
            }
        }

        return false;
    }
}