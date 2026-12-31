class Solution {
    public int findCenter(int[][] edges) {
        int a=edges[0][0],b=edges[0][1],c=edges[1][0],d=edges[1][1];
        if(a==c)
        return c;
        if(a==d)
        return d;
        if(b==c)
        return c;
        if(d==b)
        return b;
        return a;
    }
}
