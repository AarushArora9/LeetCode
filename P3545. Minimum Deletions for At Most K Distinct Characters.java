class Solution {
    public int minDeletion(String s, int k) {
        char f[]=new char[26];
        int total=0,n=s.length();
        for(char c: s.toCharArray())
        {
            f[c-'a']++;
        }
        Arrays.sort(f);
        for(int i=0;i<26-k;i++)
        {
            total+=f[i];
        }
        return total;
    }
}
