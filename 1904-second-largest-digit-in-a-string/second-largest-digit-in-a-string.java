class Solution {
    public int secondHighest(String s) {
        int max = -1, second = -1;
        for (char ch : s.toCharArray()) {
            if (Character.isDigit(ch)) {
                int num = ch - '0';
                if (num > max) {
                    second = max;
                    max = num;
                } else if (num < max && num > second) {
                    second = num;
                }
            }
        }
        return second;
    }
}