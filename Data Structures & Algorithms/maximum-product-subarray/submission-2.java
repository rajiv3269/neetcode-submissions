class Solution {
    public int maxProduct(int[] nums) {
        int prefix=1,suffix=1;
        int ans = Integer.MIN_VALUE;
        //running suffix and prefix product in single pass instead of two seperate loops
        for(int i=0;i<nums.length;i++){
            //below two conditions is to handle 0 i/p: nums=[-3,0,1,-2]
            if(prefix==0) prefix=1;
            if(suffix==0) suffix=1;
            prefix *= nums[i];
            suffix *= nums[nums.length-i-1];
            ans = Math.max(ans,Math.max(prefix,suffix));
        }
        return ans;
    }
}
