class Solution {
    public long nthSmallest(long n, int k) {
        long[][] C = new long[51][51];
        for (int i = 0; i <= 50; i++) {
            C[i][0] = 1;
            for (int j = 1; j <= i; j++) {
                C[i][j] = C[i - 1][j - 1] + C[i - 1][j];
            }
        }

        long ans = 0;
        for (int bit = 49; bit >= 0 && k > 0; bit--) {
            if (n > C[bit][k]) {
                ans |= 1L << bit;
                n -= C[bit][k];
                k--;
            }
        }
        return ans;
    }
}