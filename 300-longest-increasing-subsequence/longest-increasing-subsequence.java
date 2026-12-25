class Solution {
    
    // Recursion
    // Time Complexity : O(2^n) exponential
    // Space Complexity : O(2^n)

    public int findLcs(int prev,int ind,int n,int nums[],int[][] dp){

        if(ind == n){return 0;}

        if(dp[ind][prev+1] != -1)return dp[ind][prev+1];

        int len = 0+findLcs(prev,ind+1,n,nums,dp);

        if(prev == -1 || nums[ind]>nums[prev]){
            len = Math.max(len, 1+findLcs(ind,ind+1,n,nums,dp));
        }

        dp[ind][prev+1] = len;
        return dp[ind][prev+1];
    }
    public int lengthOfLIS(int[] nums) {

        int n= nums.length;
        int dp[][]=new int[n][n+1];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        return findLcs(-1,0,n,nums,dp);
        
    }
}