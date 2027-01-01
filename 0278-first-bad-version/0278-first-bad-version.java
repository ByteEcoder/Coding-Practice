/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int i=1;
        int l=n;
        int res=1;
        while(i<=l)
        {
            int mid=i+(l-i)/2;

            if(isBadVersion(mid)==true)
            {
                res=mid;
                l=mid-1;
            }
            if(isBadVersion(mid)==false)
            {
                i=mid+1;
            }
        }


        return res;
    }
}