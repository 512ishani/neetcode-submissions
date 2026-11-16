class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int n=numbers.length;
        int left=0;
        int right=n-1;
        while(left<right){
            if(numbers[left]+numbers[right]==target){
                break;
            }
            else if( numbers[left]+numbers[right]< target){
                left++;
            }
            else{
                right--;
            }
        }
        int [] res= new int[2];
        res[0]=left+1;
        res[1]=right+1;
        return res;
    }
}
