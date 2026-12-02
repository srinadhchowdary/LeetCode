class Solution {
    public double findMaxAverage(int[] nums, int k) {

        int n= nums.length;

        int left =0,right =0;
        int sum = 0;
        double avg = Integer.MIN_VALUE;

        while(right<n){
            sum += nums[right];

            if(right-left+1 == k){
                avg = Math.max(avg,(double)sum/k);
                sum -= nums[left];
                left++;
            
            }

            right++;
        }
        return avg;
    }
}