
class Solution {
    class pair implements Comparable<pair>{
    int ele;
    int val;
    pair(int ele,int val){
        this.ele=ele;
        this.val=val;
    }
    public int compareTo(pair that){
        return this.val-that.val;
    }
}
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map=new HashMap<>();

        for(int i=0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        PriorityQueue<pair> pq = new PriorityQueue<>();
        for(Map.Entry<Integer,Integer> entry:map.entrySet()){
            pq.offer(new pair(entry.getKey(),entry.getValue()));
            if(pq.size()>k) pq.poll();
        }
        int [] ans=new int[k];
        for(int i=0;i<k;i++){
            ans[i]=pq.poll().ele;
        }
        return ans;
        }
    }
