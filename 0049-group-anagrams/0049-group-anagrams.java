class Solution {
    public List<List<String>> groupAnagrams(String[] s) {
        HashMap<String,List<String>> map=new HashMap<>();
        List<List<String>> ans=new ArrayList<>();
        for(int i=0;i<s.length;i++){
            String st=s[i];
            char[] arr=st.toCharArray();
            Arrays.sort(arr);
            String key = new String(arr);

            if(map.containsKey(key)){
                 map.get(key).add(s[i]);
            }
            else{
                List<String> list=new ArrayList<>();
                list.add(s[i]);
                map.put(key,list);
            }
        }
        for(List<String> i:map.values()){
            ans.add(i);
        }
        return ans;
    }
}