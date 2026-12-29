class Solution {
    public boolean stoneGame(int[] piles) {
        int sum = 0;

        for (int i = 0; i < piles.length; i++) {
            if (i % 2 == 0) {
                sum += piles[i];
            } else {
                sum -= piles[i];
            }
        }

        return sum != 0;
    }
}