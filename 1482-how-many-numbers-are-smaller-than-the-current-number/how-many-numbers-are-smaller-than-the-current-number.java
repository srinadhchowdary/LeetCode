class Solution {
    public int[] smallerNumbersThanCurrent(int[] nums) {

        int n=nums.length;
        int mini=Integer.MAX_VALUE,maxi =Integer.MIN_VALUE;

        for(int i=0;i<n;i++){
            if(nums[i]> maxi){
                maxi = nums[i];
            }

            if(nums[i]<mini){
                mini = nums[i];
            }
        }

        int temp[] = new int[maxi-mini+1];
        for(int i=0;i<n;i++){
            temp[nums[i]-mini]++;
        }

        for(int i=1;i<temp.length;i++){
            temp[i] += temp[i-1];
        }

        int ans[]=new int[n];
        for(int i=0;i<n;i++){
            int idx = nums[i] - mini;
            if(idx == 0){
                ans[i] =0;
            }
            else{
                ans[i] = temp[idx-1];
            }
        }

        return ans;
        
    }
}