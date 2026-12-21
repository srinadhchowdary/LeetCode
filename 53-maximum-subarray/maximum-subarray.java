class Solution {

    public int solve(int nums[],int i,int dp[]){

        if(i == 0){
            return nums[i];
        }

        if(dp[i]!=-1)return dp[i];

        int extend = nums[i]+solve(nums,i-1,dp);
        int current = nums[i];

        dp[i] = Math.max( extend,current);

        return dp[i];
    }
    public int maxSubArray(int[] nums) {

        int n= nums.length;

        int ans = Integer.MIN_VALUE;

        int dp[]=new int[n];
        Arrays.fill(dp,-1);

        for(int i=0;i<n;i++){
            ans = Math.max(ans , solve(nums,i,dp));
        }

        return ans;
        
        
    }
}