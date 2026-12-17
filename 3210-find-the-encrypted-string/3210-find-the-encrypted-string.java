class Solution {
    public String getEncryptedString(String s, int k) {
        StringBuilder str=new StringBuilder();
        for(int i=0; i<s.length(); i++){
            str.append(s.charAt((i+k)%s.length()));
        }
        return str.toString();
    }
}