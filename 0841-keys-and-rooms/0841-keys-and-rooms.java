class Solution {
    int count=0;
    void dfs(List<List<Integer>> rooms,boolean []isVis,int n){
        isVis[n]=true;
        count++;
        for(int key:rooms.get(n)){
            if(!isVis[key]) dfs(rooms,isVis,key);
        }
    }
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        boolean[] isVis=new boolean[rooms.size()];
        dfs(rooms,isVis,0);
        return count==rooms.size();
    }
}