class Solution {
    public String smallestPalindrome(String s) {
        int[] freq=new int[26];
        for(int i=0; i<s.length(); i++){
            freq[s.charAt(i)-'a']++;
        }
        StringBuilder str=new StringBuilder();
        char mid=0;
        for(int i=0; i<26; i++){
            if(freq[i]%2==1 && mid==0){
                mid=(char) (i+'a');
            }
            int j=freq[i]/2;
            while(j>0){
                str.append((char) (i+'a'));
                j--;
            }
        }
        String res=str.toString();
        if(mid!=0) str.append(mid);
        res=res+(str.reverse());
        return res;
    }
}