class Solution {
    public int majorityElement(int[] nums) {
        //1. moor's algorithm 
        //2. checking might or might not be present ( voting )
       int candidate = 0;
       int vote = 0; 
       for(int i = 0 ; i < nums.length ; i++ ) {
          if( vote == 0) {
            candidate = nums[i];
            vote = 1;
          }
          else if( nums[i] == candidate){
            vote++ ;
          }
          else {
            vote--;
          }
       }
      return candidate;
    }
}