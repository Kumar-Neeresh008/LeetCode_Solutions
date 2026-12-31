class Solution {
    public String findCommonResponse(List<List<String>> responses) {
        Map<String,Integer> map=new HashMap<>();
        for(List<String> lst: responses){
            Set<String> set=new HashSet<>(lst);
            for(String str: set){
                map.put(str,map.getOrDefault(str,0)+1);
            }
        }
        int max=0;
        String ans="";
        for(String str: map.keySet()){
            if(map.get(str)>max){
                max=map.get(str);
                ans=str;
            }else if(max==map.get(str) && str.compareTo(ans)<0){
                ans=str;
            }
        }
        return ans;
    }
}