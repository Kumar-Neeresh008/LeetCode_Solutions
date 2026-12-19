class Solution {
    public int[] getSneakyNumbers(int[] nums) {
        int[] ans=new int[2];
        int i=0;
        while(i<nums.length){
            if(nums[i]!=nums[nums[i]]){
                int temp=nums[i];
                nums[i]=nums[nums[i]];
                nums[temp]=temp;
            }else{
                i++;
            }
        }
        int k=0;
        for(int j=0; j<nums.length; j++){
            if(nums[j]!=j){
                ans[k++]=nums[j];
            }
        }
        return ans;
    }
}