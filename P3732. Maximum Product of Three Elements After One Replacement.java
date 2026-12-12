class Solution {
    public long maxProduct(int[] nums) {
        long a=0,b=0;
        for(long i:nums)
        {
            i=Math.abs(i);
            if(i>a)
            {
                b=a;
                a=i;
            }
            else if(i>b)
            b=i;
        }
        return a*b*1_00_000;
    }
}
