class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        List<List<Integer>> ans= new ArrayList<>();
        HashSet<Integer> s1=new HashSet<>();
        HashSet<Integer> s2=new HashSet<>();
        for(int i=0;i<nums1.length;i++){
            s1.add(nums1[i]);
        }
         for(int i=0;i<nums2.length;i++){
            s2.add(nums2[i]);
        }
        ans.add(new ArrayList<>());
        for(int num:s1){
        if(!s2.contains(num)){
           ans.get(0).add(num);
        }}
         ans.add(new ArrayList<>());
        for(int num:s2){
        if(!s1.contains(num)){    
           ans.get(1).add(num);
        }
        
    }
return ans;
    }
    }