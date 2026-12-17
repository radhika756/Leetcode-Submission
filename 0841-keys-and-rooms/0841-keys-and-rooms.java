class Solution {

    void dfs(List<List<Integer>> rooms,boolean [] isV,int n){
        isV[n]=true;
        for(int key:rooms.get(n)){
            if(!isV[key]){
                dfs(rooms,isV,key);
            }
        }
    }
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
         boolean [] isV=new  boolean[rooms.size()];
         dfs(rooms,isV,0);
         for( boolean i:isV){
            if(i==false) return false;
         }
         return true;
    }
}