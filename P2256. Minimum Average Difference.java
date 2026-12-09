class Solution {
    public int minimumAverageDifference(int[] nums) {
        long min=Integer.MAX_VALUE;
        long sum=0;
        for(long i:nums)
        sum+=i;
        long sum_local=0;
        int l=nums.length;
        int min_index=l-1;
        for(int i=0;i<l;i++)
        {
            sum_local+=nums[i];
            long t=Math.abs(sum_local/(i+1)-(sum-sum_local)/Math.max(l-i-1,1));
            if(t<min)
            {
                min_index=i;
                min=t;
            }
        } 
        return min_index;
    }
}
