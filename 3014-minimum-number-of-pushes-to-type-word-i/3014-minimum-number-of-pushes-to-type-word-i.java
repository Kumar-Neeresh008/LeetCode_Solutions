class Solution {
    public int minimumPushes(String word) {
        int ans=0;
        int n=word.length();
        int i=1;
        while(n>0){
            if(n>=8){
                ans+=i*8;
                i++;
                n-=8;
            }else{
                ans+=i*n;
                n-=n;
            }
        }
        return ans;
    }
}