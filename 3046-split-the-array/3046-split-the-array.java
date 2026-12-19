class Solution {
    public boolean isPossibleToSplit(int[] nums) {
        int n=nums.length;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<n;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        for(int i:map.values()){
           if(i>2) return false;
        }
        return true;
    }
}