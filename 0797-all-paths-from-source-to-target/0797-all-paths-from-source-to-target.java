class Solution {
    void solve(int[][] graph,boolean []isV,int u,int v, List<List<Integer>> ans,List<Integer> list){
        if(u==v){
            list.add(u);
            ans.add(new ArrayList<>(list));
            list.remove(list.size()-1);
            return;
        }
        isV[u]=true;
        list.add(u);
        for(int i:graph[u]){
            if(!isV[i]){
                solve(graph,isV,i,v,ans,list);
            }
        }
        list.remove(list.size()-1);
        isV[u]=false;
    }
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        List<List<Integer>> ans=new ArrayList<>();
        boolean []isV=new boolean[graph.length];
        List<Integer> list=new ArrayList<>();
        solve(graph,isV,0,graph.length-1,ans,list);
        return ans;
    }
}