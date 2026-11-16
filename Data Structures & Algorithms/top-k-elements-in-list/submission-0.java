class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap <Integer,Integer> map=new HashMap<>();
        
        for(int i=0;i<nums.length;i++){
            if(map.containsKey(nums[i])){
                int val=map.get(nums[i]);
                map.put(nums[i],val+1);
            }
            else{
                map.put(nums[i],1);
            }
        }
        List<Integer> sortedKeys = map.entrySet().stream()
        .sorted ((a,b)->b.getValue().compareTo(a.getValue()))
        .map(Map.Entry::getKey)
        .collect(Collectors.toList());

        int [] res=new int[k];
        for(int i=0;i<k;i++){
            res[i]=sortedKeys.get(i);
        }
        return res;
    }
}