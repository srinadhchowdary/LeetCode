class Solution {
    public List<List<Integer>> generate(int numRows) {

        List<List<Integer>> l = new ArrayList<>();

        for(int i=1;i<=numRows;i++){

            List<Integer>ll = new ArrayList<>();

            for(int j=0;j<i;j++){

                if(j==0 || j == i-1)ll.add(1);
                else{
                    int sum = l.get(i-2).get(j-1)+l.get(i-2).get(j);
                    ll.add(sum);
                } 
            }
            l.add(ll);
        }
    return l;        
    }
}