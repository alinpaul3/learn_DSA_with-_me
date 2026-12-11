class Solution {
    public boolean canPartition(int[] nums) {
        int sumtotal=0;
        for(int i=0;i<nums.length;i++){
            sumtotal+=nums[i];
        }
        int sum=sumtotal/2;
        if(sumtotal%2!=0)return false;
        boolean[] dp=new boolean[sum+1];
        dp[0]=true;
        for(int num:nums){
            for(int j=sum;j>=num;j--){
                dp[j]=dp[j]||dp[j-num];
            }
        }
        return dp[sum];
    }
}