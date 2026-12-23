class Solution {
    public String longestCommonPrefix(String[] strs) {
        // String s="";
         if(strs.length==0) return "";
        // for(int i=0;i<strs[0].length();i++){
        //     for(int j=1;j<strs.length;j++){
        //         if(i>=strs[j].length()) return s;
        //         if(strs[0].charAt(i)!=strs[j].charAt(i)) return s;
        //     }
        //     s+=strs[0].charAt(i);
        // }
        // return s;


        //ANOTHER METHOD

        Arrays.sort(strs);
        String s1=strs[0];
        String s2=strs[strs.length-1];
        int i=0;
        while(i<s1.length()){
            if(s1.charAt(i)!=s2.charAt(i)) return s1.substring(0,i) ;
            i++;
        }
        return s1.substring(0,i);
    }
}