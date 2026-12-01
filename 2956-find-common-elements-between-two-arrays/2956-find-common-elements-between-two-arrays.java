class Solution {
    public int[] findIntersectionValues(int[] nums1, int[] nums2) {
       int arr[] =new int[2];
       HashSet<Integer> s1=new HashSet<>();
       HashSet<Integer> s2=new HashSet<>();
       for(int n:nums1){
        s1.add(n);
       }
        for(int n:nums2){
        s2.add(n);
       }
       for(int i=0;i<nums1.length;i++){
        if(s2.contains(nums1[i])){
            arr[0]++;
        }
       }
       for(int i=0;i<nums2.length;i++){
        if(s1.contains(nums2[i])){
            arr[1]++;
        }
       }
        
       return arr;
    }
}