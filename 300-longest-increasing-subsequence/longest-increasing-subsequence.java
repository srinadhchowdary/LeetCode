class Solution {
    public int lengthOfLIS(int[] nums) {

        // printing the LIS


        int n = nums.length;

        int dp[]=new int[n];
        int hash[]= new int[n];

        Arrays.fill(dp,1);
        int maxi = 1;
        int lastIndex = 0;

        for(int i=0;i<n;i++){
            hash[i] = i;
            for(int prev = 0;prev<i;prev++){

                if(nums[i]> nums[prev] &&  1+dp[prev]>dp[i]){

                    dp[i] = 1+dp[prev];
                    hash[i] = prev;

                }  
            }

            if(dp[i]>maxi){
                maxi = dp[i];
                lastIndex = i;
            }
        }

        int lis[]=new int[maxi];
        lis[0] = nums[lastIndex];
        int index = 1;


        while(hash[lastIndex] != lastIndex){
            lastIndex = hash[lastIndex];
            lis[index] = nums[lastIndex];
            index++;
        }

        for(int x= maxi-1;x>=0;x--){
            System.out.print(lis[x]);
        }

    return maxi;
        
    }
}