class Solution {
    public int minimumPushes(String word) {
        int[] freq=new int[26];
        for(int i=0; i<word.length(); i++){
            freq[word.charAt(i)-'a']++;
        }
        Arrays.sort(freq);
        int ans=0;
        int j=0;
        for(int i=25; i>=0; i--){
            if(freq[i]>0){
                if(j<8){
                    ans+=freq[i];
                }else if(j>=8 && j<16){
                    ans+=freq[i]*2;
                }else if(j>=16 && j<24){
                    ans+=freq[i]*3;
                }else{
                    ans+=freq[i]*4;
                }
                j++;
            }else{
                continue;
            }
        }
        return ans;
    }
}