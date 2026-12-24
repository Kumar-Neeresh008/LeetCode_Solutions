class Solution {
    public int bulbSwitch(int n) {
        // int count=0;
        // boolean[] bulb=new boolean[n+1];
        // for(int i=1; i<=n; i++){
        //     for(int j=i; j<=n; j+=i){
        //         bulb[j]=!bulb[j];
        //     }
        // }
        // for(boolean on: bulb){
        //     if(on) count++;
        // }
        // return count;   TLE
        return (int) Math.sqrt(n);
    }
}