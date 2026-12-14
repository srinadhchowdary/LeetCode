class Solution {
    public int majorityElement(int[] nums) {


        int count = 1;
        int ele = nums[0];
        int n= nums.length;

        for(int i=1;i<n;i++){

            if(nums[i] == ele){
                count++;
            }
            else{
                count--;
            }

            if(count == 0){
                ele = nums[i];
                count=1;
            }

        }

        int count2=0;
        for(int j=0;j<n;j++){
            if(nums[j] == ele){
                count2 ++;
            }
        }
        
        if(count2 > n/2){
            return ele;
        }
        return -1;
        
    }   
}