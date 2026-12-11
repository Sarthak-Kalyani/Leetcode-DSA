class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();
        int[] pre = new int[n + 1];
        int[] suf = new int[n + 1];
        pre[0] = 0;
        for (int i = 0; i < n; i++) {
            int j = pre[i];
            while (j < m && t.charAt(j) != s.charAt(i)) j++;
            pre[i + 1] = j == m ? m + 1 : j + 1;
        }
        suf[n] = m;
        for (int i = n - 1; i >= 0; i--) {
            int j = suf[i + 1] - 1;
            while (j >= 0 && t.charAt(j) != s.charAt(i)) j--;
            suf[i] = j;
        }
        if (pre[n] <= m) return true;
        for (int i = 0; i < n; i++) {
            if (pre[i] < suf[i + 1]) return true;
        }
        return false;
    }
}