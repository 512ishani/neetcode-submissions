class Solution {
    public int[] productExceptSelf(int[] nums) {
        int numZeros=0;
        int prod=1;
        int [] res=new int [nums.length];
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0){
                numZeros++;
            }
            prod*=nums[i];
        }
        if(numZeros<=1){
            for(int i=0;i<nums.length;i++)
            {if(nums[i]==0){
                System.out.println("inside if");
                int fina=1;
                for(int it=0;it<nums.length;it++){
                    if(nums[it]!=0){
                        System.out.println("it "+it+" nums[it] "+nums[it]);
                        System.out.println("fina "+fina);
                        fina*=nums[it];
                    }
                }
                res[i]=fina;
            }
            else{
                res[i]=prod/nums[i];
            }}
        }
        else{
            Arrays.fill(res,0);
        }
        return res;
    }
}  
