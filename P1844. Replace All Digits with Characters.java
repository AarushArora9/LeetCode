class Solution {
    public String replaceDigits(String s) {
        char c[]=s.toCharArray();
        for(int i=0;i<c.length-1;i+=2)
            c[i+1]=(char)(c[i+1]+c[i]-'0');
        return new String(c);
    }
}
