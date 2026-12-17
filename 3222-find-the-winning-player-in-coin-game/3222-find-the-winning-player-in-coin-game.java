class Solution {
    public String winningPlayer(int x, int y) {
        boolean flag=false;
        while(x>0 && y>3){
            flag=!flag;
            x-=1;
            y-=4;
        }
        if(flag) return "Alice";
        else return "Bob";
    }
}