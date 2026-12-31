class Solution {

    // Time complexity : O(nlogn)+O(n^2 * (max len of string))
    // Space Complexity : O(n)


    public boolean checkpossible(String word1,String word2){

        if(word1.length() != word2.length()+1)return false;

        int first = 0,second = 0;

        while(first<word1.length()){

            if(second<word2.length() && word1.charAt(first) == word2.charAt(second)){
                first++;
                second++;
            }
            else{
                first++;
            }
        }

        if(first == word1.length() && second == word2.length()){
            return true;
        }
        return false;
    }
    public int longestStrChain(String[] words) {

        Arrays.sort(words,(a,b)->a.length()-b.length());

        int n= words.length;

        int dp[]=new int[n];
        Arrays.fill(dp,1);
        int maxi = 1;

        for(int i=0;i<n;i++){
            for(int prev = 0;prev<i;prev++){
                if(checkpossible(words[i],words[prev]) && dp[i]<1+dp[prev]){
                    dp[i] = 1+dp[prev];
                }
            }

            if(dp[i]>maxi){
                maxi = dp[i];
            }
        }

        return maxi;
        
    }
}