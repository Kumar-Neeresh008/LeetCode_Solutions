class Solution {
    public long minOperationsToMakeMedianK(int[] nums, int k) {
        Arrays.sort(nums);
        int n=nums.length;
        int med=n/2;
        long ans=0;
        if(nums[med]==k) return 0;
        if(nums[med]>k){
            while(med>=0 && nums[med]>k){
                ans+=(long) (nums[med]-k);
                med--;
            }
        }else{
            while(med<n && nums[med]<k){
                ans+=(long) (k-nums[med]);
                med++;
            }
        }
        return ans;
    }
}