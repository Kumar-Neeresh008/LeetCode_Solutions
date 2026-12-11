class Solution {
    public String clearDigits(String s) {
        String ans="";
        for(int i=0; i<s.length(); i++){
            char ch=s.charAt(i);
            if(ch=='0' || ch=='1' || ch=='2' || ch=='3' || ch=='4'  || ch=='5' || ch=='6' || ch=='7' || ch=='8' || ch=='9'){
                ans=ans.substring(0,ans.length()-1);
            }else{
                ans=ans+ch;
            }
        }
        return ans;
    }
}