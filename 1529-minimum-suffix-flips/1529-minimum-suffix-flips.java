class Solution {
    public int minFlips(String target) {
        char flag='0';
        int count=0;
        for(int i=0; i<target.length(); i++){
            if(target.charAt(i)!=flag){
                count++;
                if(flag=='0') {
                    flag='1';
                }else {
                    flag='0';
                }
            }
        }
        return count;
    }
}