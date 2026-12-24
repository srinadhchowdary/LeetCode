class Solution {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {

        int len = flowerbed.length;
        
        if(n==0)return true;
        if(len==1 && flowerbed[0]==0 && n==1)return true;
         
        for(int i=0;i<len;i++){

            if(i==0 && flowerbed[0] == 0 && flowerbed[i+1]==0){
                flowerbed[0] = 1;
                n--;
            }
            else if(i == len-2 && flowerbed[len-2] == 0 && flowerbed[len-1] == 0){
                flowerbed[len-1] = 1;
                n--;
            }
            else{
                if( i>0 && flowerbed[i] == 0 && flowerbed[i-1]==0 && flowerbed[i+1] == 0){
                    flowerbed[i] = 1;
                    n--;
                }
            }

            if(n==0)return true;
        }

        return false;
    }
}