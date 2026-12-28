class Solution {
    public int maxNumberOfBalloons(String text) {


        int arr[]=new int[26];
        String s = "balloon";
        for(int i=0;i<s.length();i++){
            arr[s.charAt(i)-'a']++;
        }

        int arr1[]=new int[26];
        for(int i=0;i<text.length();i++){
            arr1[text.charAt(i)-'a']++;
        }

        int ans = Integer.MAX_VALUE;
        for(int i=0;i<26;i++){

            if(arr[i]>0){
                ans = Math.min(ans,arr1[i]/arr[i]);
            }
        }

        return ans;
        
    }
}