class Solution {
    public long subArrayRanges(int[] nums) {
        return sum(nums, true) - sum(nums, false);
    }
    private long sum(int[] nums, boolean isMax) {
        int n = nums.length;
        Stack<Integer> stack = new Stack<>();
        long total = 0;
        for (int i = 0; i <= n; i++) {
            while (!stack.isEmpty() && (i == n || 
                   (isMax ? nums[stack.peek()] < nums[i] : nums[stack.peek()] > nums[i]))) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                int right = i;
                total += (long) nums[mid] * (mid - left) * (right - mid);
            }
            if (i < n) stack.push(i);
        }
        return total;
    }
}