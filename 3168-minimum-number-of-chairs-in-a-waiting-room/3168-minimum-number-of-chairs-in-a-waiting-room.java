class Solution {
    public int minimumChairs(String s) {
        int ans=0;
        int curr=0;
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i)=='E'){
                curr++;
            }else{
                curr--;
            }
            ans=Math.max(curr,ans);
        }
        return ans;
    }
}