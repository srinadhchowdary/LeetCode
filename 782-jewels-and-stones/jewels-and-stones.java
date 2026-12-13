class Solution {
    public int numJewelsInStones(String jewels, String stones) {

        int l1 = jewels.length();
        
        Stack<Character> stk = new Stack<>();

        for(int i=0;i<l1;i++){
            stk.push(jewels.charAt(i));
        }

        int ans = 0;

        for(int j=0;j<stones.length();j++){
            if(stk.contains(stones.charAt(j))){
                ans++;
            }
        }
        return ans;
    }
}