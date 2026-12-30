class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n = arr.length;
        Map<String, Integer> count = new HashMap<>();

        for(int i = 0; i<n ; i++){
            count.put(arr[i], count.getOrDefault(arr[i], 0) + 1);
        }

        for( int i = 0 ; i< n ; i++){
            if(count.get(arr[i]) == 1){
                k--;
                if( k == 0){
                    return arr[i];
                }
            }
        }
        return "" ;
    }
}