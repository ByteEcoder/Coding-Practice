class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        int lc = 0;
        int rc = nums.length;
        int res = 0;
        long lsum = 0;
        long rsum = Arrays.stream(nums).asLongStream().sum();
        long currAvg = Long.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            lsum += nums[i];
            lc++;
            rsum -= nums[i];
            rc--;

            if (rc > 0 && Math.abs((lsum / lc) - (rsum / rc)) < currAvg) {
                res = i;
                currAvg = Math.abs((lsum / lc) - (rsum / rc));
            } else if (rc == 0 && Math.abs((lsum / lc)) < currAvg) {
                res = i;
                currAvg = Math.abs((lsum / lc));

            }
        }

        return res;
    }
}