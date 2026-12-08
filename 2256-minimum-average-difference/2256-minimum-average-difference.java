class Solution {
    public int minimumAverageDifference(int[] nums) {
        long min=Long.MAX_VALUE;
        int ans=0;
        int n=nums.length;
        long nextsum=0;
        for(int i=0; i<n; i++){
            nextsum+=nums[i];
        }
        long prevsum=0;
        for(int i=0; i<n; i++){
            long avg1=(long) ((prevsum+nums[i])/(i+1));
            long avg2=0;
            if(i!=n-1){
                avg2=((nextsum-nums[i])/(n-i-1));
            }
            if(Math.abs(avg1-avg2)<min){
                min=Math.abs(avg1-avg2);
                ans=i;
            }
            prevsum+=nums[i];
            nextsum-=nums[i];
        }
        return ans;
    }
}