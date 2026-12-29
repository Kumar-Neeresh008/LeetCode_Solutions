class Solution {
    public long calculateScore(String[] instructions, int[] values) {
        int n=values.length;
        long score=0;
        boolean[] visit=new boolean[n];
        int i=0;
        while(i>=0 && i<n){
            if(i<0 || i>n || visit[i]) break;
            visit[i]=true;
            if(instructions[i].equals("add")){
                score+=values[i];
                i++;
            }else{
                i+=values[i];
            }
        }
        return score;
    }
}