class Solution {
    public boolean digitCount(String num) {
       HashMap<Integer,Integer> map=new HashMap<>();
       for(int i=0;i<num.length();i++){
        map.put((num.charAt(i) - '0'),map.getOrDefault((num.charAt(i) - '0'),0)+1);
       } 
       for(int i=0;i<num.length();i++){
        int digit = num.charAt(i) - '0';

            if (map.getOrDefault(i, 0) != digit) {
                return false;
            }
       }
       return true;
    }
}