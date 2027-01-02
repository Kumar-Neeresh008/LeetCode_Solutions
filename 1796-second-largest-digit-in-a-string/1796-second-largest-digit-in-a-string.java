class Solution {
    public int secondHighest(String s) {
        int fl=Integer.MIN_VALUE;
        int sl=Integer.MIN_VALUE;
        for(int i=0; i<s.length(); i++){
            char ch=s.charAt(i);
            if(ch>='0' && ch<='9'){
                int d=ch-'0';
                if(d>fl){
                    sl=fl;
                    fl=d;
                }else if(d!=fl && d>sl){
                    sl=d;
                }
            }
        }
        if(sl==Integer.MIN_VALUE){
            return -1;
        }else{
            return sl;
        }
    }
}