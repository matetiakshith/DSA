/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int le = 1, ri = n;
        while (le < ri) {
            int mid = (le + ri) >>> 1;
            if (isBadVersion(mid))
                ri = mid;      
            else
                le = mid + 1;  
        }
        return le;

    }
}