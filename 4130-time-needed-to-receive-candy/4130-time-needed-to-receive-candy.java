class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        int ans=0;
        while(numChildren>0){
            int left=0;
            if(numAdults>=4){
                numAdults-=4;
            }else{
                left=(4-numAdults);
                numAdults=0;
            }
            if((numChildren+1)>(left+8)){
                numChildren-=(8+left);
            }else{
                break;
            }
            ans+=5;
        }
        return ans;
    }
}