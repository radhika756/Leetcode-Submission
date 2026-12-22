class Solution {
    public int minDeletion(String s, int k) {
        int minDel=0;
        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<s.length();i++){
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
        }
        while(map.size()>k){
            int minFreq=Integer.MAX_VALUE;
            char c=' ';
            for(Map.Entry<Character,Integer> entry:map.entrySet()){
                if(entry.getValue()<minFreq){
                    minFreq=entry.getValue();
                    c=entry.getKey();
                }
            }
            minDel+=minFreq;
            map.remove(c);
        }
        return minDel;
    }
}