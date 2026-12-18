class Solution {
    public String stringHash(String s, int k) {
        StringBuilder ans=new StringBuilder();
        int n=s.length();
        for(int i=0; i<n; i+=k){
            int sum=0;
            String str=s.substring(i,i+k);
            for(int j=0; j<k; j++){
                sum+=str.charAt(j)-'a';
            }
            sum%=26;
            ans.append((char) (sum+97));
        }
        return ans.toString();
    }
}