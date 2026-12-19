class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int c=0;
        int n=s.length();
        for(String i: words)
        {
            if(!s.startsWith(i,c))
            return false;
            c+=i.length();
            if(c==n)
            return true;
        }
        return false;
    }
}
