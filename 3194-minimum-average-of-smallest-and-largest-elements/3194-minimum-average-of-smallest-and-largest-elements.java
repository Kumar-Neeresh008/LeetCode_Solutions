class Solution {
    public double minimumAverage(int[] nums) {
        int n=nums.length;
        Arrays.sort(nums);
        double min=Double.MAX_VALUE;
        for(int i=0; i<n/2; i++){
            min=Math.min(min,((double) nums[i]+(double) nums[n-i-1])/2);
        }
        return min;
    }
}