class Solution {
int count=0;
    void dfs(List<List<Integer>> rooms,boolean [] isV,int n){
        isV[n]=true;
        count++;
        for(int key:rooms.get(n)){
            if(!isV[key]){
                dfs(rooms,isV,key);
            }
        }
    }
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
         boolean [] isV=new  boolean[rooms.size()];
         dfs(rooms,isV,0);
         return count==rooms.size();
    }
}