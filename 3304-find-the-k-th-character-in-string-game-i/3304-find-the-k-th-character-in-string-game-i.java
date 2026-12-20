class Solution {
    public char kthCharacter(int k) {
        String word="a";
        if(k==1) return 'a';
        while(word.length()<k){
            String str="";
            for(int i=0; i<word.length(); i++){
                str+=(char) (word.charAt(i)+1);
            }
            word=word+str;
        }
        return word.charAt(k-1);
    }
}