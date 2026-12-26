class Solution {

    public int minEatingSpeed(int[] piles, int h) {
        int left = 1;
        int right = 1000000000;
        
        while(left <= right){ // performing binary search
            int mid = left + (right - left) / 2; // doing in that way, to handle overflow instead of left + right / 2
            // if koko can eat, mid bananas per hour in less then or equals to h time
            if(canEatInTime(piles, mid, h)) right = mid - 1; // means decrement our right pointer to optimise better solution 
            else left = mid + 1; // if not true, increment left pointer
        }
        return left; 
    }

    boolean canEatInTime(int[] piles, int k, int h){
        long res = 0;
        for(int i = 0; i<piles.length; i++){
            res += piles[i] / k;
            if(piles[i] % k != 0){
                res++;
            }
        }
        return res <= h;
    }
}
