class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int maxFactor = n;
        int[] freq = new int[maxFactor + 1];
        int minPrice = Integer.MAX_VALUE;
        for (int[] item : items) {
            freq[item[0]]++;
            minPrice = Math.min(minPrice, item[1]);
        }
        int[] gain = new int[maxFactor + 1];
        for (int f = 1; f <= maxFactor; f++) {
            for (int multiple = f; multiple <= maxFactor; multiple += f) {
                gain[f] += freq[multiple];
            }
            gain[f]--;
        }
        java.util.Arrays.sort(items, (x, y) -> Integer.compare(x[1], y[1]));
        long remaining = budget;
        long answer = 0;
        for (int[] item : items) {
            int factor = item[0];
            int price = item[1];
            if ((long) price >= 2L * minPrice) break;
            if (gain[factor] <= 0) continue;
            long take = Math.min(gain[factor], remaining / price);
            answer += 2 * take;
            remaining -= take * price;
        }
        answer += remaining / minPrice;
        return (int) answer;
    }
}