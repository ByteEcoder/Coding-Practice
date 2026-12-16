class Solution {
    int n;
    int res;
    public int findPeakElement(int[] nums) {
        n=nums.length;
        int l=0;
        int r=n-1;     
        while(l<r)
        {
            int mid=l+(r-l)/2;
            if(nums[mid]<nums[mid+1])
            {
                l=mid+1;
            }

            else
                r=mid;
        }
        return l;
    }
}