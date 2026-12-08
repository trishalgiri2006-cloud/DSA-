class Solution {
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);
        int i=0,j=0,content=0;
        while(i<g.length && j<s.length){
            if(g[i]<=s[j]){
                content++;
                i++;
                j++;
            }
            else{
                j++;
            }

        }
        return content;
    
        
    }
}