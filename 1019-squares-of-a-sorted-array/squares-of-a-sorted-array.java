class Solution {
    public int[] sortedSquares(int[] nums) {

        int left=0,right=nums.length-1;
        int arr[]=new int[nums.length];

        int x=nums.length-1;

        int n= nums.length;

        while(left<=right){
            int leftsquare = nums[left]*nums[left];
            int rightsquare = nums[right]*nums[right];


            if(leftsquare > rightsquare){
                arr[x] = leftsquare;
                x--;
                left++;
            }
            else{
                arr[x] = rightsquare;
                x--;
                right--;
            }
        }

        return arr;
        
    }
}