class Solution {
    public boolean isPrefixString(String s, String[] words) {
        if(words[0].length()>s.length()) return false;
        int j=0;
        int i=0;
        while(j<words.length && i<s.length()){
            if(i+words[j].length() > s.length()) return false;
            if(!words[j].equals(s.substring(i,i+words[j].length()))){
                return false;
            }
            i+=words[j].length();
            j++;
        }
        return i==s.length();
    }
}