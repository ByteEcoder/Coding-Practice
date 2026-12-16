class Solution {
    int n;
    int res;
    public int findPeakElement(int[] nums) {
        n=nums.length;
        res=0;
        if(n==2)
            {
                if(nums[0]>nums[1])
                    return 0;
                else
                    return 1;
            }

        for(int i=1;i<n;i++)
        {
            if(i<n-1 && nums[i-1]<nums[i] && nums[i]>nums[i+1])
            {
                return i;
            }
            else if(i==n-1 && nums[i-1]<nums[i] )
            {
                return i;
            }



            
        }
        return res;
    }
}