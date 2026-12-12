class Solution {
    class Pair implements Comparable<Pair>{
        int x,y;
        Pair(int x,int y){
            this.x=x;
            this.y=y;
        }
    
    public int compareTo(Pair that){
        return that.getDis()-this.getDis();
    }
    public int getDis(){
        return x*x+y*y;
    }
    }
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<Pair> pq=new  PriorityQueue<>();
        for(int point[]:points){
            int x=point[0],y=point[1];
            pq.offer(new Pair(x,y));
            if(pq.size()>k) pq.poll();
        }
        int [][] ans=new int[k][2];
        int i=0;
        while(!pq.isEmpty()){
            Pair obj=pq.poll();
            ans[i]=new int[]{obj.x,obj.y};
            i++;
        }
        return ans;
    }
}