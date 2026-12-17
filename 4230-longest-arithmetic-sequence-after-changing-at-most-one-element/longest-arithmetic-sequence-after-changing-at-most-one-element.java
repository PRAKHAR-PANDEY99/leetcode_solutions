class Solution {
    public int longestArithmetic(int[] a) {
        int n = a.length, best = 2, s = 0;
        // last three segments: difference (d) and number of differences (c)
        int d1 = 0, c1 = 0, d2 = 0, c2 = 0, d3 = 0, c3 = 0;
        while (s < n - 1) {
            // find the current segment a[s..e]
            int D = a[s+1] - a[s], e = s + 1;
            while (e + 1 < n && a[e+1] - a[e] == D) e++;
            int len = e - s + 1;
            // just change one neighbour
            best = Math.max(best, Math.min(n, len + 1));
            // join backwards: change a[s-1]
            if (s >= 2 && a[s] - a[s-2] == 2 * D) {
                int left = (c2 == 1 && c3 > 0 && d3 == D) ? c3 + 1 : 1;
                best = Math.max(best, left + 1 + len);
            }
            // only one element after the break: change a[e+1]
            if (e + 2 < n && a[e+2] - a[e] == 2 * D)
                best = Math.max(best, len + 2);
            // shift the history
            d3 = d2; c3 = c2;
            d2 = d1; c2 = c1;
            d1 = D;  c1 = len - 1;

            s = e;   // next segment shares this element
        }
        return best;
    }
}