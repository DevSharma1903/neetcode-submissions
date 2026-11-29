class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] pre = new int[nums.length];
        int[] post = new int[nums.length];

        for(int i=0; i<nums.length; i++){
            if(i==0){
                pre[i] = nums[i];
            }
            else{
                pre[i] = nums[i]*pre[i-1];
            }
        }

        for(int i=nums.length-1; i>=0; i--){
            if(i==nums.length-1){
                post[i] = nums[i];
            }
            else{
                post[i] = nums[i]*post[i+1];
            }
        }

        int[] ans = new int[nums.length];
        for(int i=0; i<nums.length; i++){
            if(i==0){
                ans[i] = 1*post[i+1];
            }
            else if(i==nums.length-1){
                ans[i] = 1*pre[i-1];
            }
            else{
                ans[i] = pre[i-1]*post[i+1];
            }
        }

        return ans;
    }
}  
