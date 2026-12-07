class Solution {
    public int[] sortedSquares(int[] nums) {
        int n=nums.length;
        int[] res=new int[n];
        int r=n-1;
        int l=0;
        int idx=n-1;
        while(l<=r)
        {
            if(Math.abs(nums[l])<=Math.abs(nums[r]))
            {
                res[idx--]=nums[r]*nums[r];
                r--;
            }
            else
            {
                res[idx--]=nums[l]*nums[l];
                l++;
            }
        }
        return res;
    }
}