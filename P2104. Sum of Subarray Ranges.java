class Solution {
    public long subArrayRanges(int[] nums) {
        int n=nums.length;
        long sumMax=0,sumMin=0;
        for(int i=0;i<n;i++)
        {
            int l=i-1;
            while(l>=0 && nums[l]<=nums[i])
            l--;
            int r=i+1;
            while(r<n && nums[r]<nums[i] )
            r++;
            sumMax+=(long)nums[i]*(i-l)*(r-i);
        }
        for(int i=0;i<n;i++)
        {
            int l=i-1;
            while(l>=0 && nums[l]>=nums[i])
            l--;
            int r=i+1;
            while(r<n && nums[r]>nums[i] )
            r++;
            sumMin+=(long)nums[i]*(i-l)*(r-i);
        }
        return sumMax-sumMin;
    }
}
