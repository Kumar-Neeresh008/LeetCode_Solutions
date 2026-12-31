class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int[] freq=new int[26];
        for(int i=0; i<word.length(); i++){
            freq[word.charAt(i)-'a']++;
        }
        int sum=0;
        for(int i=0; i<limits.length; i++){
            sum+=Math.min(limits[i],freq[chars.charAt(i)-'a']);
        }
        return sum;
    }
}