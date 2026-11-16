class Solution {

    public String encode(List<String> strs) {
        StringBuilder encoded_string = new StringBuilder();
        for(int i=0;i<strs.size();i++){
            encoded_string.append(strs.get(i).length()).append("#").append(strs.get(i));
        }
        return encoded_string.toString();
    }

    public List<String> decode(String str) {
        List <String> al=new ArrayList<>();
        int i = 0;
        while (i < str.length()) {
            int slash = str.indexOf('#', i);
            int size = Integer.parseInt(str.substring(i, slash));
            i = slash + 1 + size;
            al.add(str.substring(slash + 1, i));
        }
        return al;
    }
}