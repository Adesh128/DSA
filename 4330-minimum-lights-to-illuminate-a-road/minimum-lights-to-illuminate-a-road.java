class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Mark coverage using difference array
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int l = Math.max(0, i - lights[i]);
                int r = Math.min(n - 1, i + lights[i]);

                diff[l]++;
                diff[r + 1]--;
            }
        }

        int ans = 0;
        int cover = 0;
        int i = 0;

        while (i < n) {
            cover += diff[i];

            if (cover > 0) {
                i++;
            } else {
                ans++;

                // Place additional bulb at i + 1
                int pos = Math.min(n - 1, i + 1);

                // It covers pos-1, pos and pos+1
                int l = Math.max(0, pos - 1);
                int r = Math.min(n - 1, pos + 1);

                diff[l]++;
                diff[r + 1]--;

                cover++;
                i++;
            }
        }

        return ans;
    }
}