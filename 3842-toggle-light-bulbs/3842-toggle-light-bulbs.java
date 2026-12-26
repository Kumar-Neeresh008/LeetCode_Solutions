class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> lst=new ArrayList<>();
        boolean[] status=new boolean[101];
        for(int i=0; i<bulbs.size(); i++){
            status[bulbs.get(i)]=!status[bulbs.get(i)];
        }
        for(int i=0; i<101; i++){
            if(status[i]) lst.add(i);
        }
        Collections.sort(lst);
        return lst;
    }
}