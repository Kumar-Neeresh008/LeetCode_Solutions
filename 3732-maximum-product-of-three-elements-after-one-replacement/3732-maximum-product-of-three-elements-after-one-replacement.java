class Solution {
    public long maxProduct(int[] nums) {
        int max=Integer.MIN_VALUE;
        int smax=Integer.MIN_VALUE;
        for(int i=0; i<nums.length; i++){
            if(Math.abs(nums[i])>max){
                smax=max;
                max=Math.abs(nums[i]);
            }else if(Math.abs(nums[i])>smax){
                smax=Math.abs(nums[i]);
            }
        }
        return (long)Math.abs((long) max*(long) smax*(long) 1e5);
    }
}