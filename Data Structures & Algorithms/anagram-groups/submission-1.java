class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap <String,List<String>> map=new HashMap <>();
        for(int i=0;i<strs.length;i++){
            char [] arr= strs[i].toCharArray();
            Arrays.sort(arr);
            String sorted=new String(arr);
            if(map.containsKey(sorted)){
                List <String> val=map.get(sorted);
                val.add(strs[i]);
            }
            else{
                ArrayList <String> tempAL=new ArrayList<>();
                tempAL.add(strs[i]);
                map.put(sorted,tempAL);
            }
        }
       List<List<String>> al = new ArrayList<>();
       for (List<String> group : map.values()) {
           al.add(group);
       }
       return al;
    }
}
