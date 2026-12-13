class Solution {
    public String replaceDigits(String s) {
        StringBuilder str=new StringBuilder();
        for(int i=0; i<s.length(); i++){
            char ch=s.charAt(i);
            if(ch>='0' && ch<='9'){
                str.append((char) (s.charAt(i-1)+(s.charAt(i)-'0')));
            }else{
                str.append(ch);
            }
        }
        return str.toString();
    }
}