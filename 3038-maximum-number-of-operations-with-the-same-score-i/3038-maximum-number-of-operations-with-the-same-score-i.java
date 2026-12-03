class Solution {
    public int maxOperations(int[] nums) {
       int n=nums.length/2;
       n*=2;
       if(n<2) return 0;
       if(n==2) return 1;
       int sum=nums[0]+nums[1];
       int ans=1;
       for(int i=2; i<n; i+=2){
        if((nums[i]+nums[i+1])==sum){
            ans++;
        }else{
            break;
        }
       }
       return ans;
    }
}