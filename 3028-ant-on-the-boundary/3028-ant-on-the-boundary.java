class Solution {
    public int returnToBoundaryCount(int[] nums) {
        int unit=0;
        int count=0;
        for(int i=0; i<nums.length; i++){
            unit+=nums[i];
            if(unit==0){
                count++;
            }
        }
        return count;
    }
}