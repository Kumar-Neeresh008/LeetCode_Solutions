class Solution {
    public int numberOfAlternatingGroups(int[] colors) {
        int n=colors.length;
        int ans=0;
        if(colors[0]!=colors[1] && colors[0]!=colors[n-1]) ans++;
        if(colors[0]!=colors[n-1] && colors[n-2]!=colors[n-1]) ans++;
        for(int i=1; i<n-1; i++){
            if(colors[i]!=colors[i-1] && colors[i]!=colors[i+1]) ans++;
        }
        return ans;
    }
}