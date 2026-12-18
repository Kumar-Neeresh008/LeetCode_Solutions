class Solution {
    void combination(int ind,List<String> ans,StringBuilder str,HashMap<Character,String> map,String digits){
        if(ind>=digits.length()){
            ans.add(str.toString());
            return;
        }
        String letters=map.get(digits.charAt(ind));
        for(int i=0; i<letters.length(); i++){
            str.append(letters.charAt(i));
            combination(ind+1,ans,str,map,digits);
            str.deleteCharAt(str.length()-1);
        }
    }
    public List<String> letterCombinations(String digits) {
        HashMap<Character,String> map=new HashMap<>();
        map.put('2',"abc");
        map.put('3',"def");
        map.put('4',"ghi");
        map.put('5',"jkl");
        map.put('6',"mno");
        map.put('7',"pqrs");
        map.put('8',"tuv");
        map.put('9',"wxyz");
        List<String> ans=new ArrayList<>();
        StringBuilder str=new StringBuilder();
        combination(0,ans,str,map,digits);
        return ans;
    }
}