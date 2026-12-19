class Solution {
    public boolean isMonotonic(int[] arr) {
        boolean isIn=true;
        boolean isDec=true;
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]>arr[i+1]){
                isIn=false;
            }
            else if(arr[i]<arr[i+1]){
                isDec=false;
            }
        }
        return (isIn || isDec);
    }
}