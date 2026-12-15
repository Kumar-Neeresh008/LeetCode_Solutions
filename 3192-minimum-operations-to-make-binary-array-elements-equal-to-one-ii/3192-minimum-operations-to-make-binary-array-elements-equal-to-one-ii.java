class Solution {
    public int minOperations(int[] nums) {
        int count=0;
        int f=1;
        for(int i=0; i<nums.length; i++){
            if(nums[i]!=f){
                count++;
                if(f==1) f=0;
                else f=1;
            }
        }
        return count;
    }
}