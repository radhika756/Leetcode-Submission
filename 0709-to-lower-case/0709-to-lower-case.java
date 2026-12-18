class Solution {
    public String toLowerCase(String s) {
        String ans="";
        for(int i=0;i<s.length();i++){
           char ch=Character.toLowerCase( s.charAt(i));
           ans=ans+ch;
        }
        return ans;
    }
}