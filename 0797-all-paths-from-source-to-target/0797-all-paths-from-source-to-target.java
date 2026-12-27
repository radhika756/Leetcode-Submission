class Solution {
    void dfs(int[][] graph,int u,int v, List<List<Integer>> ans,List<Integer> list,boolean isV[]){
    if(u==v){
        list.add(u);
        ans.add(new ArrayList<>(list));
        list.remove(list.size()-1);
    }
    isV[u]=true;
    list.add(u);
    for(int i:graph[u]){
        if(!isV[i]){
            dfs(graph,i,v,ans,list,isV);
        }
    }
    list.remove(list.size()-1);
    isV[u]=false;
    }

    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> list=new ArrayList<>();
        boolean isV[]=new boolean[graph.length];
        dfs(graph,0,graph.length-1,ans,list,isV);
        return ans;
    }
}