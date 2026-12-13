class Solution {
    public String shiftingLetters(String s, int[] shifts) {
        long sum=0;
        for(int i=0; i<shifts.length; i++){
            sum+=(long) shifts[i];
        } 
        StringBuilder str=new StringBuilder();
        for(int i=0; i<shifts.length; i++){
            char ch=s.charAt(i);
            long t=sum%26;
            str.append((char) ('a'+(ch-'a'+t)%26));
            sum-=(long) shifts[i];
        }  
        return str.toString();
    }
}