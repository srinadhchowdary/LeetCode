class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {

        int maxi = candies[0];

        for(int i:candies){
            if(i>maxi){
                maxi = i;
            }
        }

        List<Boolean> b = new ArrayList<>();
        for(int i:candies){
            if(i+extraCandies >= maxi){
                b.add(true);
            }
            else{
                b.add(false);
            }
        }
        return b;
    }
}