class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        boolean isV[]=new boolean[rooms.size()];
        Queue<Integer>q=new LinkedList<>();
        int count=0;
        q.offer(0);
        while(!q.isEmpty()){
            int temp=q.poll();
            count++;
            isV[temp]=true;
            for(int i:rooms.get(temp)){
                if(!isV[i]){
                    isV[i]=true;
                    q.offer(i);
                }
            }
        }
        return count==rooms.size();
    }
}