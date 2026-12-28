class Solution {
    public int trap(int[] height) {
        int n = height.length;
        // 1. initialise prefix and sufix
        int[] prefix = new int[n];
        int[] sufix = new int[n];
        
        //2. initialise prefix value 
        prefix[0] = height[0];

        //3. add values to prefix
        for(int i = 1; i < n; i++ ){
            prefix[i] = Math.max( height[i] , prefix[i - 1]) ;
        }

        // 2.1 initialise sufix value 
        sufix[n - 1] = height[n - 1];

        //3.1 add values to sufix
        for( int i = n - 2; i >= 0 ; i--){
            sufix[i] = Math.max( height[i] , sufix[i + 1]);
        }

        // 4. initialise a varible to store the result 
        int waterlogged = 0;
        // min[ prefix array and sufix array ] - height that is answer 

        //5. value of waterlogged 
        for(int i = 0; i < n ; i++){
            waterlogged += (Math.min(prefix[i] , sufix[i])) - height[i] ;
        }
        return waterlogged ;
    }
}