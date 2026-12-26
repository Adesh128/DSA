class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        int n = bulbs.size();
        boolean[] bulb = new boolean[101];

        for (int i = 0; i < n; i++) {
            int num = bulbs.get(i);
            bulb[num] = !bulb[num];
        }

        List<Integer> ans = new ArrayList<>();

        for (int i = 0; i < bulb.length; i++) {
            if (bulb[i]) {
                ans.add(i);
            }
        }

        return ans;
    }
}