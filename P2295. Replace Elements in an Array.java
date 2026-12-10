class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int map[]=new int[1_000_001];
        int n=nums.length;
        for(int i=0;i<n;i++)
        map[nums[i]]=i;
        for(int i[]:operations)
        {
          int t=map[i[0]];       
          nums[t]=i[1];
          map[i[1]]=t;
        }
        return nums;
    }
}
