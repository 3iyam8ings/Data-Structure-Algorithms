class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
       int longest = 0 ;
       for(int i = 0 ; i < nums.length ; i++){
        set.add(nums[i]);
       } 
       for(int current : set){
        if(!set.contains(current - 1)) {
            int correctno = current ;
            int length = 1 ;
            while(set.contains(correctno +1)){
                correctno++;
                length++;
            }
           longest = Math.max(longest , length );
        }
       }
       return longest ;
    }
}