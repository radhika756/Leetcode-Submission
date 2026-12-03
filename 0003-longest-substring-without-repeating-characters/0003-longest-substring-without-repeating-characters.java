class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> set=new HashSet<>();
       int i=0,max=0,len=0;
       for(int j=0;j<s.length();){
        char ch=s.charAt(j);
        if(!set.contains(ch)){
            set.add(ch);
            len=j-i+1;
            max=Math.max(max,len);
            j++;
        }
        else{
            set.remove(s.charAt(i));
            i++;
        }
       }
       return max;
    }
}