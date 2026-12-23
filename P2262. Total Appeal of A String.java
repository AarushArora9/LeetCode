class Solution {
    public long appealSum(String s) {
        int f[]=new int[26];
        Arrays.fill(f,-1);
        long ans=0,sum=0;
        for(int i=0;i<s.length();i++)
        {
            int c=s.charAt(i)-'a';
            sum+=i-f[c];
            ans+=sum;
            f[c]=i;
        }
        return ans;
    }
}
