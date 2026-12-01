class Solution {
    public int maximumSetSize(int[] nums1, int[] nums2) {
        Set<Integer> set1=new HashSet<>();
        Set<Integer> set2=new HashSet<>();
        int n=nums1.length;
        for(int i=0; i<nums1.length; i++){
            set1.add(nums1[i]);
            set2.add(nums2[i]);
        }
        int n1=Math.min(set1.size(),n/2);
        int n2=Math.min(set2.size(),n/2);
        int c=0;
        for(int i: set1){
            if(set2.contains(i)){
                c++;
            }
        }
        int totalunique=set1.size()+set2.size()-c;
        return Math.min(n1+n2 , totalunique);
    }
}