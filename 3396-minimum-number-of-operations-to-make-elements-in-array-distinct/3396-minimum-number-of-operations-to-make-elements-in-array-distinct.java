class Solution {
    public int minimumOperations(int[] nums) {
        boolean[] visited=new boolean[101];
        for(int i=nums.length-1; i>=0; i--){
            if(visited[nums[i]]){
                if((i-0+1)%3==0){
                    return (i-0+1)/3;
                }else{
                    return ((i-0+1)/3)+1;
                }
            }
            visited[nums[i]]=true;
        }
        return 0;
    }
}