class Solution {
    public long subArrayRanges(int[] nums) {
        long ans=0;
        for(int i=0; i<nums.length; i++){
            long max=(long) nums[i];
            long min=(long) nums[i];
            for(int j=i; j<nums.length; j++){
                max=Math.max(max,(long) nums[j]);
                min=Math.min(min,(long) nums[j]);
                ans+=(max-min);
            }
        }
        return ans;
    }
}