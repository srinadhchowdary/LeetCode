class Solution {

    public int lowerbound(int low,int high,List<Integer> arr,int ele){

        while(low<high){
            int mid = low+(high-low)/2;

            if(arr.get(mid) >= ele){
                high = mid;
            }
            else{
                low = mid+1;
            }
        }
        return low;
    }
    public int lengthOfLIS(int[] nums) {
        

        // Binary Search Approach

        int n= nums.length;
        List<Integer> arr = new ArrayList<>();
        arr.add(nums[0]);
        int len = 1;

        for(int i=1;i<n;i++){

            if(nums[i]>arr.get(arr.size()-1)){
                arr.add(nums[i]);
                len++;
            }
            else{
                int ind = lowerbound(0,arr.size(),arr,nums[i]);
                arr.set(ind,nums[i]);
            }
        }
        return len;
    }
}