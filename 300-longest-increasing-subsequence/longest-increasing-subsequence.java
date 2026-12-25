class Solution {
    
    // Space Optimisation
    // Time Complexity : O(N x N) 
    // Space Complexity : O(N x N)

    public int lengthOfLIS(int[] nums) {

        int n= nums.length;
        int prev[]=new int[n+1];

        for(int ind = n-1;ind>=0;ind--){

            int curr[]=new int[n+1];


            for(int prev_ind = ind-1;prev_ind >= -1;prev_ind--){
                
                int len = 0+prev[prev_ind+1];

                if(prev_ind == -1 || nums[ind]>nums[prev_ind]){
                    len = Math.max(len, 1+prev[ind+1]);
                }

                curr[prev_ind+1] = len;
            }
            prev  = curr;
        }

        return prev[0];

        
        
    }
}