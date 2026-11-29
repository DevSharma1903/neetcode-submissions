class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int max = 0;
        for(int i: piles){
            max = Math.max(max, i);
        }
        
        int l=1; 
        int r=max;
        int mid=0;

        while(l<=r){
            mid = l + (r-l)/2;
            long time = calcTime(mid, piles);
            if(time>h){
                l=mid+1;
            }
            else{
                r=mid-1;
            }
        }

        return l;
    }

    public long calcTime(int mid, int[] piles){
        long sum=0;
        for(int i: piles){
            sum += (int)Math.ceil((double)i/mid);
        }

        return sum;
    }
}
