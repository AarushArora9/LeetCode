class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int s_len=s.length();
        int sub_len=sub.length();
        boolean allowed[][]=new boolean[128][128];
        for (char[] m : mappings) {
            allowed[m[0]][m[1]]=true;
        }
        loop1: for(int i=0;i+sub_len<=s_len;i++)
        {
            boolean match=true;
            for(int j=0;j<sub_len;j++)
            {
                char d=s.charAt(j+i);
                char e=sub.charAt(j);
                if(e==d)
                continue;
                if (d != e && !allowed[e][d]) 
                {
                    match=false;
                    break;
                }        
            }
            if (match)       
            return true;     
        }
        return false;
    }
}
