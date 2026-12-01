class Solution {
    public int removeElement(int[] nums, int val) {

        int n=nums.length;

        int i=0,j=0;


        while(j<n){
            if(nums[j] != val){
                int temp = nums[j];
                nums[j] = nums[i];
                nums[i] = temp;
                i++;
            }
            j++;
        }
        return i;
    }
}