class Solution {
    public long appealSum(String s) {
        int[] last = new int[26];
        Arrays.fill(last, -1);
        long current = 0;
        long ans = 0;
        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';
            current += i - last[c];
            last[c] = i;
            ans += current;
        }
        return ans;
    }
}