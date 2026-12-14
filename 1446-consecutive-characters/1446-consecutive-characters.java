class Solution {
    public int maxPower(String s) {
      int ans=0;
      int max=1;
      if(s.length()==1) return 1;
      for(int i=1; i<s.length(); i++){
        if(s.charAt(i)==s.charAt(i-1)){
            max++;
        }else{
            max=1;
        }
        ans=Math.max(ans,max);
      } 
      return ans; 
    }
}