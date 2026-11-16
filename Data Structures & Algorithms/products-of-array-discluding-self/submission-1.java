class Solution {
    public int[] productExceptSelf(int[] nums) {
        int numZeros=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0){
                numZeros++;
            }
        }
        int [] res=new int[nums.length];
        if(numZeros==0){
            int prod=1;
            for(int i=0;i<nums.length;i++){
                prod*=nums[i];
            }
            for(int i=0;i<res.length;i++){
                res[i]=prod/nums[i];
            }
        }
        else if( numZeros==1){
            int prod=1;
            int idx=0;
            for(int i=0;i<nums.length;i++){
                if(nums[i]==0) {
                    idx=i;
                    continue;
                }
                prod*=nums[i];
            }
            Arrays.fill(res,0);
            res[idx]=prod;
        }
        else{
            Arrays.fill(res,0);
        }
        return res;
    }
}  
