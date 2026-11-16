class Solution {
    public int maxNum(int [] piles){
        int res=Integer.MIN_VALUE;
        for(int i=0;i<piles.length;i++){
            res=Math.max(res,piles[i]);
        }
        return res;
    }
    public int minEatingSpeed(int[] piles, int h) {
        int l=1;
        int r=maxNum(piles);
        int res=r;
        while(l<=r){
            int mid=(l+r)/2;
            long totalTime=0;
            for(int p : piles){
                totalTime+=Math.ceil((double)p/mid);
            }
            if(totalTime<=h){
                res=mid;
                r=mid-1;
            }
            else{
                l=mid+1;
            }
        }
        return res;
    }
}
