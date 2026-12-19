class Solution {
    public int[] transformArray(int[] nums) {
        for(int i=0;i<nums.length;i++){
           if(nums[i]%2==0){
            nums[i]=0;
           } 
           else nums[i]=1;
        }
        //Arrays.sort(nums);
        int i=0;
        int j=nums.length-1;
        while(i<j){
            if(nums[i]==1 && nums[j]==0){
                int temp=nums[i];
                nums[i]=nums[j];
                nums[j]=temp;
                i++;
                j--;
            }
            else if(nums[j]==1) j--;
            else i++;
        }
        return nums;
    }
}