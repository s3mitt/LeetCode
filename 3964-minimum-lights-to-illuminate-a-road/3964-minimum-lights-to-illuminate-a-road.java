class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n];

        for (int i = 0; i < n; i++) {
            int v = lights[i];

            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);

                diff[left]++;

                if (right + 1 < n) {
                    diff[right + 1]--;
                }
            }
        }

        int coverage = 0;
        int darkCount = 0;
        int ans = 0;

        for (int i = 0; i < n; i++) {
            coverage += diff[i];

            if (coverage == 0) {
                darkCount++;
            } else {
                ans += (darkCount + 2) / 3;
                darkCount = 0;
            }
        }
        ans += (darkCount + 2) / 3;
        return ans;
    }
}