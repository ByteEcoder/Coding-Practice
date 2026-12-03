class Solution {
    public int[] sortArray(int[] nums) {
        divide(nums,0,nums.length-1);

        return nums;
    }
    public void divide(int[] nums,int s, int e)
    {
        if(s>=e) return;

        int m=(s+e)/2;

        divide(nums,s,m);
        divide(nums,m+1,e);

        merge(nums,s,e,m);
        
    }
    public void merge(int[] nums,int s, int e,int m)
    {
        int temp[]=new int[e-s+1];
        int l=s;
        int r=m+1;
        int idx=0;
        while(l<=m && r<=e)
        {
            if(nums[l]>=nums[r])
            {
                temp[idx++]=nums[r];
                r++;
            }

            else{
                temp[idx++]=nums[l];
                l++;
            }
        }

        while(l<=m)
        {
            temp[idx++]=nums[l];
            l++;
        }

        while(r<=e)
        {
            temp[idx++]=nums[r];
            r++;
        }
        for(int i=s;i<=e;i++)
        {
            nums[i]=temp[i-s];
        }

    }

}