/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int h=n,l=0;
        while(h>l)
        {
            int m=l+(h-l)/2;
            if(isBadVersion(m))
            {h=m;}
            else
            {l=m+1;}
        }        
        return l;
    }
}
